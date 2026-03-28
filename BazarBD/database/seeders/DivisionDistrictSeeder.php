<?php

namespace Database\Seeders;

use Illuminate\Database\Seeder;
use App\Models\Division;
use App\Models\District;

class DivisionDistrictSeeder extends Seeder
{
    public function run(): void
    {
        $divisions = [
            [
                'name' => 'Dhaka',
                'slug' => 'dhaka',
                'name_bn' => 'ঢাকা',
                'primary_color' => '#E63946',
                'accent_color' => '#FF6B6B',
                'tagline' => 'The Heartbeat of Bangladesh',
                'districts' => [
                    ['name' => 'Dhaka', 'slug' => 'dhaka', 'name_bn' => 'ঢাকা', 'tagline' => 'Capital of dreams', 'description' => 'The pulsing capital city, hub of commerce and culture.'],
                    ['name' => 'Gazipur', 'slug' => 'gazipur', 'name_bn' => 'গাজীপুর', 'tagline' => 'Industrial powerhouse', 'description' => 'Garment industry capital with sprawling factories and green outskirts.'],
                    ['name' => 'Narayanganj', 'slug' => 'narayanganj', 'name_bn' => 'নারায়ণগঞ্জ', 'tagline' => 'Dundee of the East', 'description' => 'Historic river port famous for jute and muslin trade.'],
                    ['name' => 'Tangail', 'slug' => 'tangail', 'name_bn' => 'টাঙ্গাইল', 'tagline' => 'Land of the tangail sari', 'description' => 'Renowned for handloom saris and cottage industries.'],
                    ['name' => 'Kishoreganj', 'slug' => 'kishoreganj', 'name_bn' => 'কিশোরগঞ্জ', 'tagline' => 'Haor wetlands', 'description' => 'Scenic wetlands and rich agricultural heritage.'],
                    ['name' => 'Manikganj', 'slug' => 'manikganj', 'name_bn' => 'মানিকগঞ্জ', 'tagline' => 'Gateway to the west', 'description' => 'Cultural crossroads with historic zamindari heritage.'],
                    ['name' => 'Munshiganj', 'slug' => 'munshiganj', 'name_bn' => 'মুন্সীগঞ্জ', 'tagline' => 'Ancient Bikrampur', 'description' => 'Archaeological treasure trove and historic Buddhist centre.'],
                    ['name' => 'Narsingdi', 'slug' => 'narsingdi', 'name_bn' => 'নরসিংদী', 'tagline' => 'Textile hub', 'description' => 'Major handloom and power-loom textile production centre.'],
                    ['name' => 'Faridpur', 'slug' => 'faridpur', 'name_bn' => 'ফরিদপুর', 'tagline' => 'Sweet makers', 'description' => 'Known for delicious sweets and rich Padma river culture.'],
                    ['name' => 'Gopalganj', 'slug' => 'gopalganj', 'name_bn' => 'গোপালগঞ্জ', 'tagline' => 'Historic homeland', 'description' => 'Birthplace of Bangabandhu and a land of rivers.'],
                    ['name' => 'Madaripur', 'slug' => 'madaripur', 'name_bn' => 'মাদারীপুর', 'tagline' => 'River delta life', 'description' => 'Riverine district with vibrant ferry-based commerce.'],
                    ['name' => 'Rajbari', 'slug' => 'rajbari', 'name_bn' => 'রাজবাড়ী', 'tagline' => 'Sweet Rajbari', 'description' => 'Famous for its traditional sweets and agricultural produce.'],
                    ['name' => 'Shariatpur', 'slug' => 'shariatpur', 'name_bn' => 'শরীয়তপুর', 'tagline' => 'Padma riverbank', 'description' => 'Scenic Padma riverfront living with agrarian roots.'],
                ],
            ],
            [
                'name' => 'Chattogram',
                'slug' => 'chattogram',
                'name_bn' => 'চট্টগ্রাম',
                'primary_color' => '#0077B6',
                'accent_color' => '#00B4D8',
                'tagline' => 'Port City of Opportunity',
                'districts' => [
                    ['name' => 'Chattogram', 'slug' => 'chattogram', 'name_bn' => 'চট্টগ্রাম', 'tagline' => 'Port city', 'description' => 'Bangladesh\u2019s main seaport and commercial capital.'],
                    ['name' => 'Cox\'s Bazar', 'slug' => 'coxs-bazar', 'name_bn' => 'কক্সবাজার', 'tagline' => 'World\'s longest beach', 'description' => 'Famous for the unbroken 120km sandy beach and tourism.'],
                    ['name' => 'Comilla', 'slug' => 'comilla', 'name_bn' => 'কুমিল্লা', 'tagline' => 'Land of roshmalai', 'description' => 'Famous for sweets, Mainamati ruins, and fertile farmland.'],
                    ['name' => 'Brahmanbaria', 'slug' => 'brahmanbaria', 'name_bn' => 'ব্রাহ্মণবাড়িয়া', 'tagline' => 'Cultural heart', 'description' => 'Rich musical heritage and cultural tradition centre.'],
                    ['name' => 'Chandpur', 'slug' => 'chandpur', 'name_bn' => 'চাঁদপুর', 'tagline' => 'Hilsa capital', 'description' => 'Famous for Hilsa fish from the Meghna-Padma confluence.'],
                    ['name' => 'Feni', 'slug' => 'feni', 'name_bn' => 'ফেনী', 'tagline' => 'Border town charm', 'description' => 'Strategic border district with growing trade activity.'],
                    ['name' => 'Lakshmipur', 'slug' => 'lakshmipur', 'name_bn' => 'লক্ষ্মীপুর', 'tagline' => 'Meghna delta', 'description' => 'Riverine delta community with rich fishing traditions.'],
                    ['name' => 'Noakhali', 'slug' => 'noakhali', 'name_bn' => 'নোয়াখালী', 'tagline' => 'Spirited legacy', 'description' => 'Known for spirited people, education, and fertile land.'],
                    ['name' => 'Rangamati', 'slug' => 'rangamati', 'name_bn' => 'রাঙ্গামাটি', 'tagline' => 'Lake district', 'description' => 'Stunning Kaptai Lake and indigenous Chakma heritage.'],
                    ['name' => 'Khagrachhari', 'slug' => 'khagrachhari', 'name_bn' => 'খাগড়াছড়ি', 'tagline' => 'Hill tract beauty', 'description' => 'Verdant hills with diverse indigenous communities.'],
                    ['name' => 'Bandarban', 'slug' => 'bandarban', 'name_bn' => 'বান্দরবান', 'tagline' => 'Cloud mountain', 'description' => 'Home to Bangladesh\'s highest peaks and hill tribes.'],
                ],
            ],
            [
                'name' => 'Rajshahi',
                'slug' => 'rajshahi',
                'name_bn' => 'রাজশাহী',
                'primary_color' => '#FF6B35',
                'accent_color' => '#FF9F1C',
                'tagline' => 'Silk City, Mango Paradise',
                'districts' => [
                    ['name' => 'Rajshahi', 'slug' => 'rajshahi', 'name_bn' => 'রাজশাহী', 'tagline' => 'Silk City', 'description' => 'Famous for silk, mangoes, and the historic Varendra Museum.'],
                    ['name' => 'Bogura', 'slug' => 'bogura', 'name_bn' => 'বগুড়া', 'tagline' => 'Doi & dahi capital', 'description' => 'Famous for yogurt, ancient Mahasthangarh, and agriculture.'],
                    ['name' => 'Chapainawabganj', 'slug' => 'chapainawabganj', 'name_bn' => 'চাঁপাইনবাবগঞ্জ', 'tagline' => 'Mango heaven', 'description' => 'The mango capital of Bangladesh with fruit orchards everywhere.'],
                    ['name' => 'Joypurhat', 'slug' => 'joypurhat', 'name_bn' => 'জয়পুরহাট', 'tagline' => 'Sugar mill town', 'description' => 'Agricultural district known for sugar production.'],
                    ['name' => 'Naogaon', 'slug' => 'naogaon', 'name_bn' => 'নওগাঁ', 'tagline' => 'Paharpur heritage', 'description' => 'Home to the UNESCO World Heritage Somapura Mahavihara.'],
                    ['name' => 'Natore', 'slug' => 'natore', 'name_bn' => 'নাটোর', 'tagline' => 'Kachagolla sweets', 'description' => 'Famous for Kachagolla sweets and the Uttara Ganabhaban.'],
                    ['name' => 'Nawabganj', 'slug' => 'nawabganj', 'name_bn' => 'নবাবগঞ্জ', 'tagline' => 'Barind tract', 'description' => 'Rich Barind tract agriculture and historical sites.'],
                    ['name' => 'Pabna', 'slug' => 'pabna', 'name_bn' => 'পাবনা', 'tagline' => 'Textile tradition', 'description' => 'Mental health pioneer district with traditional handlooms.'],
                ],
            ],
            [
                'name' => 'Khulna',
                'slug' => 'khulna',
                'name_bn' => 'খুলনা',
                'primary_color' => '#2D6A4F',
                'accent_color' => '#52B788',
                'tagline' => 'Gateway to the Sundarbans',
                'districts' => [
                    ['name' => 'Khulna', 'slug' => 'khulna', 'name_bn' => 'খুলনা', 'tagline' => 'Sundarbans gateway', 'description' => 'Industrial city and gateway to the Sundarbans mangrove.'],
                    ['name' => 'Bagerhat', 'slug' => 'bagerhat', 'name_bn' => 'বাগেরহাট', 'tagline' => 'Mosque city', 'description' => 'UNESCO Heritage site of Khan Jahan Ali\'s mosques.'],
                    ['name' => 'Chuadanga', 'slug' => 'chuadanga', 'name_bn' => 'চুয়াডাঙ্গা', 'tagline' => 'Border agriculture', 'description' => 'Fertile agricultural district near the Indian border.'],
                    ['name' => 'Jessore', 'slug' => 'jessore', 'name_bn' => 'যশোর', 'tagline' => 'Flower city', 'description' => 'The flower and date-palm gur capital of Bangladesh.'],
                    ['name' => 'Jhenaidah', 'slug' => 'jhenaidah', 'name_bn' => 'ঝিনাইদহ', 'tagline' => 'Green belt', 'description' => 'Lush agricultural heartland with historical significance.'],
                    ['name' => 'Kushtia', 'slug' => 'kushtia', 'name_bn' => 'কুষ্টিয়া', 'tagline' => 'Land of Lalon', 'description' => 'Cultural capital, home of Lalon Shah and folk tradition.'],
                    ['name' => 'Magura', 'slug' => 'magura', 'name_bn' => 'মাগুরা', 'tagline' => 'Quiet beauty', 'description' => 'Peaceful agricultural district with serene rural landscapes.'],
                    ['name' => 'Meherpur', 'slug' => 'meherpur', 'name_bn' => 'মেহেরপুর', 'tagline' => 'Independence origin', 'description' => 'Where Bangladesh\'s independence was formally declared in 1971.'],
                    ['name' => 'Narail', 'slug' => 'narail', 'name_bn' => 'নড়াইল', 'tagline' => 'Brush-stroke district', 'description' => 'Famous for painters and artists, especially SM Sultan.'],
                    ['name' => 'Satkhira', 'slug' => 'satkhira', 'name_bn' => 'সাতক্ষীরা', 'tagline' => 'Shrimp coast', 'description' => 'Major shrimp farming and Sundarbans border district.'],
                ],
            ],
            [
                'name' => 'Sylhet',
                'slug' => 'sylhet',
                'name_bn' => 'সিলেট',
                'primary_color' => '#52B788',
                'accent_color' => '#95D5B2',
                'tagline' => 'Land of Tea Gardens',
                'districts' => [
                    ['name' => 'Sylhet', 'slug' => 'sylhet', 'name_bn' => 'সিলেট', 'tagline' => 'Tea garden city', 'description' => 'City of tea gardens, Shahjalal shrine, and NRI remittances.'],
                    ['name' => 'Habiganj', 'slug' => 'habiganj', 'name_bn' => 'হবিগঞ্জ', 'tagline' => 'Tea & gas', 'description' => 'Rich in natural gas and surrounded by lush tea gardens.'],
                    ['name' => 'Moulvibazar', 'slug' => 'moulvibazar', 'name_bn' => 'মৌলভীবাজার', 'tagline' => 'Waterfalls & tea', 'description' => 'Home to Madhabkunda waterfall and Sri Mangal tea gardens.'],
                    ['name' => 'Sunamganj', 'slug' => 'sunamganj', 'name_bn' => 'সুনামগঞ্জ', 'tagline' => 'Haor kingdom', 'description' => 'Tanguar Haor Ramsar site and stunning wetland landscapes.'],
                ],
            ],
            [
                'name' => 'Barishal',
                'slug' => 'barishal',
                'name_bn' => 'বরিশাল',
                'primary_color' => '#4895EF',
                'accent_color' => '#7EC8E3',
                'tagline' => 'Venice of Bengal',
                'districts' => [
                    ['name' => 'Barishal', 'slug' => 'barishal', 'name_bn' => 'বরিশাল', 'tagline' => 'Venice of the East', 'description' => 'City of rivers, launch ghats, and the best guavas.'],
                    ['name' => 'Barguna', 'slug' => 'barguna', 'name_bn' => 'বরগুনা', 'tagline' => 'Coastal resilience', 'description' => 'Coastal district battling cyclones with remarkable resilience.'],
                    ['name' => 'Bhola', 'slug' => 'bhola', 'name_bn' => 'ভোলা', 'tagline' => 'Island district', 'description' => 'Largest riverine island in Bangladesh, rich in agriculture.'],
                    ['name' => 'Jhalokati', 'slug' => 'jhalokati', 'name_bn' => 'ঝালকাঠি', 'tagline' => 'Floating market', 'description' => 'Famous for its floating guava markets on the canals.'],
                    ['name' => 'Patuakhali', 'slug' => 'patuakhali', 'name_bn' => 'পটুয়াখালী', 'tagline' => 'Kuakata beach', 'description' => 'Home to Kuakata beach where both sunrise and sunset are visible.'],
                    ['name' => 'Pirojpur', 'slug' => 'pirojpur', 'name_bn' => 'পিরোজপুর', 'tagline' => 'Sweetmeat town', 'description' => 'Known for tasty sandesh sweets and riverine lifestyle.'],
                ],
            ],
            [
                'name' => 'Rangpur',
                'slug' => 'rangpur',
                'name_bn' => 'রংপুর',
                'primary_color' => '#FFBE0B',
                'accent_color' => '#FFD166',
                'tagline' => 'Golden Harvest of the North',
                'districts' => [
                    ['name' => 'Rangpur', 'slug' => 'rangpur', 'name_bn' => 'রংপুর', 'tagline' => 'Northern capital', 'description' => 'Major northern city with Carmichael College and Tista riverfront.'],
                    ['name' => 'Dinajpur', 'slug' => 'dinajpur', 'name_bn' => 'দিনাজপুর', 'tagline' => 'Lychee land', 'description' => 'Famous for delicious lychees and the Kantajew Temple.'],
                    ['name' => 'Gaibandha', 'slug' => 'gaibandha', 'name_bn' => 'গাইবান্ধা', 'tagline' => 'River chars', 'description' => 'Char islands on the Brahmaputra and resilient farming communities.'],
                    ['name' => 'Kurigram', 'slug' => 'kurigram', 'name_bn' => 'কুড়িগ্রাম', 'tagline' => 'Flood plains', 'description' => 'Flood-prone northern district with strong community spirit.'],
                    ['name' => 'Lalmonirhat', 'slug' => 'lalmonirhat', 'name_bn' => 'লালমনিরহাট', 'tagline' => 'Border district', 'description' => 'Northern border district with Tista Barrage and enclaves.'],
                    ['name' => 'Nilphamari', 'slug' => 'nilphamari', 'name_bn' => 'নীলফামারী', 'tagline' => 'Blue lotus land', 'description' => 'Named after blue lotus flowers, rich in agriculture.'],
                    ['name' => 'Panchagarh', 'slug' => 'panchagarh', 'name_bn' => 'পঞ্চগড়', 'tagline' => 'Tea of the north', 'description' => 'Northernmost district, emerging tea gardens and Himalayan vistas.'],
                    ['name' => 'Thakurgaon', 'slug' => 'thakurgaon', 'name_bn' => 'ঠাকুরগাঁও', 'tagline' => 'Archaeological trail', 'description' => 'Ancient ruins and peaceful northern countryside.'],
                ],
            ],
            [
                'name' => 'Mymensingh',
                'slug' => 'mymensingh',
                'name_bn' => 'ময়মনসিংহ',
                'primary_color' => '#40916C',
                'accent_color' => '#74C69D',
                'tagline' => 'Land of Folklore & Learning',
                'districts' => [
                    ['name' => 'Mymensingh', 'slug' => 'mymensingh', 'name_bn' => 'ময়মনসিংহ', 'tagline' => 'Education city', 'description' => 'Home to BAU and rich Mymensingh Giti folk heritage.'],
                    ['name' => 'Jamalpur', 'slug' => 'jamalpur', 'name_bn' => 'জামালপুর', 'tagline' => 'River confluence', 'description' => 'District at the Brahmaputra river with growing industry.'],
                    ['name' => 'Netrokona', 'slug' => 'netrokona', 'name_bn' => 'নেত্রকোনা', 'tagline' => 'Haor fisheries', 'description' => 'Scenic haor wetlands with rich freshwater fisheries.'],
                    ['name' => 'Sherpur', 'slug' => 'sherpur', 'name_bn' => 'শেরপুর', 'tagline' => 'Hill border', 'description' => 'Scenic foothills of Garo Hills with diverse communities.'],
                ],
            ],
        ];

        foreach ($divisions as $divisionData) {
            $districts = $divisionData['districts'];
            unset($divisionData['districts']);

            $division = Division::create($divisionData);

            foreach ($districts as $districtData) {
                $division->districts()->create($districtData);
            }
        }
    }
}
