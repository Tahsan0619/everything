<?php

namespace App\Models;

use Illuminate\Database\Eloquent\Factories\HasFactory;
use Illuminate\Database\Eloquent\Model;
use Illuminate\Database\Eloquent\Relations\BelongsTo;
use Illuminate\Database\Eloquent\Relations\HasMany;

class Product extends Model
{
    use HasFactory;

    protected $fillable = [
        'vendor_id',
        'category_id',
        'name',
        'name_bn',
        'slug',
        'short_description',
        'description',
        'thumbnail',
        'price',
        'sale_price',
        'sale_start',
        'sale_end',
        'stock',
        'low_stock_threshold',
        'sku',
        'barcode',
        'weight',
        'dimensions',
        'free_shipping',
        'shipping_cost',
        'meta_title',
        'meta_description',
        'og_image',
        'status',
        'views',
        'avg_rating',
        'review_count',
    ];

    protected function casts(): array
    {
        return [
            'price' => 'decimal:2',
            'sale_price' => 'decimal:2',
            'shipping_cost' => 'decimal:2',
            'weight' => 'decimal:2',
            'avg_rating' => 'decimal:2',
            'sale_start' => 'datetime',
            'sale_end' => 'datetime',
            'free_shipping' => 'boolean',
            'stock' => 'integer',
            'views' => 'integer',
            'review_count' => 'integer',
        ];
    }

    public function vendor(): BelongsTo
    {
        return $this->belongsTo(Vendor::class);
    }

    public function category(): BelongsTo
    {
        return $this->belongsTo(Category::class);
    }

    public function images(): HasMany
    {
        return $this->hasMany(ProductImage::class)->orderBy('sort_order');
    }

    public function variants(): HasMany
    {
        return $this->hasMany(ProductVariant::class);
    }

    public function reviews(): HasMany
    {
        return $this->hasMany(Review::class);
    }

    public function wishlists(): HasMany
    {
        return $this->hasMany(Wishlist::class);
    }

    public function flashSales(): HasMany
    {
        return $this->hasMany(FlashSale::class);
    }

    public function orderItems(): HasMany
    {
        return $this->hasMany(OrderItem::class);
    }

    public function scopePublished($query)
    {
        return $query->where('status', 'published');
    }

    public function scopeInStock($query)
    {
        return $query->where('stock', '>', 0);
    }

    public function scopeOnSale($query)
    {
        return $query->whereNotNull('sale_price')
            ->where('sale_price', '>', 0)
            ->where(function ($q) {
                $q->whereNull('sale_start')->orWhere('sale_start', '<=', now());
            })
            ->where(function ($q) {
                $q->whereNull('sale_end')->orWhere('sale_end', '>=', now());
            });
    }

    public function getEffectivePriceAttribute(): float
    {
        if ($this->sale_price && $this->sale_price > 0) {
            $now = now();
            $startOk = !$this->sale_start || $this->sale_start <= $now;
            $endOk = !$this->sale_end || $this->sale_end >= $now;
            if ($startOk && $endOk) {
                return (float) $this->sale_price;
            }
        }
        return (float) $this->price;
    }

    public function getDiscountPercentageAttribute(): int
    {
        if ($this->sale_price && $this->price > 0) {
            return (int) round((($this->price - $this->sale_price) / $this->price) * 100);
        }
        return 0;
    }

    public function getPrimaryImageAttribute(): ?string
    {
        $primary = $this->images->firstWhere('is_primary', true);
        return $primary ? $primary->image_url : $this->thumbnail;
    }

    public function isLowStock(): bool
    {
        return $this->stock > 0 && $this->stock <= $this->low_stock_threshold;
    }

    public function isOutOfStock(): bool
    {
        return $this->stock <= 0;
    }

    public function getRouteKeyName(): string
    {
        return 'slug';
    }
}
