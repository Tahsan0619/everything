<?php

namespace Database\Seeders;

use App\Models\User;
use Illuminate\Database\Console\Seeds\WithoutModelEvents;
use Illuminate\Database\Seeder;

class DatabaseSeeder extends Seeder
{
    use WithoutModelEvents;

    /**
     * Seed the application's database.
     */
    public function run(): void
    {
        $this->call([
            DivisionDistrictSeeder::class,
        ]);

        // Create admin user
        User::factory()->create([
            'name' => 'Admin',
            'email' => 'admin@bazarbd.com',
            'role' => 'superadmin',
            'phone' => '01700000000',
            'is_active' => true,
        ]);

        // Create test vendor
        User::factory()->create([
            'name' => 'Test Vendor',
            'email' => 'vendor@bazarbd.com',
            'role' => 'vendor',
            'phone' => '01800000000',
            'is_active' => true,
        ]);

        // Create test buyer
        User::factory()->create([
            'name' => 'Test Buyer',
            'email' => 'buyer@bazarbd.com',
            'role' => 'buyer',
            'phone' => '01900000000',
            'is_active' => true,
        ]);
    }
}
