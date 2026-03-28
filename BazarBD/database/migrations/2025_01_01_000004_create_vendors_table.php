<?php

use Illuminate\Database\Migrations\Migration;
use Illuminate\Database\Schema\Blueprint;
use Illuminate\Support\Facades\Schema;

return new class extends Migration
{
    public function up(): void
    {
        Schema::create('vendors', function (Blueprint $table) {
            $table->id();
            $table->foreignId('user_id')->constrained('users')->cascadeOnDelete();
            $table->string('store_name');
            $table->string('slug')->unique();
            $table->text('description')->nullable();
            $table->string('logo')->nullable();
            $table->string('banner')->nullable();
            $table->string('phone', 15)->nullable();
            $table->string('email')->nullable();
            $table->string('address')->nullable();
            $table->foreignId('division_id')->nullable()->constrained('divisions')->nullOnDelete();
            $table->foreignId('district_id')->nullable()->constrained('districts')->nullOnDelete();
            $table->enum('kyc_status', ['pending', 'submitted', 'approved', 'rejected'])->default('pending');
            $table->string('national_id_front')->nullable();
            $table->string('national_id_back')->nullable();
            $table->string('trade_license')->nullable();
            $table->enum('status', ['active', 'inactive', 'suspended'])->default('inactive');
            $table->decimal('commission_rate', 5, 2)->default(10.00);
            $table->decimal('balance', 12, 2)->default(0.00);
            $table->string('bkash_number', 15)->nullable();
            $table->string('bank_name')->nullable();
            $table->string('bank_account_number')->nullable();
            $table->string('bank_branch')->nullable();
            $table->timestamp('kyc_approved_at')->nullable();
            $table->timestamps();

            $table->index('slug');
            $table->index('user_id');
            $table->index('kyc_status');
            $table->index('status');
            $table->index('division_id');
            $table->index('district_id');
            $table->index('created_at');
        });
    }

    public function down(): void
    {
        Schema::dropIfExists('vendors');
    }
};
