<?php

namespace App\Http\Middleware;

use App\Models\Product;
use Closure;
use Illuminate\Http\Request;
use Symfony\Component\HttpFoundation\Response;

class TrackProductView
{
    public function handle(Request $request, Closure $next): Response
    {
        $response = $next($request);

        $product = $request->route('product');

        if ($product instanceof Product) {
            $sessionKey = 'viewed_product_' . $product->id;

            if (!session()->has($sessionKey)) {
                $product->increment('views');
                session([$sessionKey => true]);
            }
        }

        return $response;
    }
}
