@extends('layouts.admin')

@section('title', 'Email Templates – BazarBD Admin')

@section('content')
<div class="space-y-6">
    <h1 class="text-2xl font-bold text-gray-900">Email Templates</h1>

    @include('components.flash-message')

    <!-- Email Settings -->
    <div class="bg-white rounded-xl shadow-sm border p-6">
        <h2 class="font-bold text-gray-800 mb-4">SMTP Configuration</h2>
        <form method="POST" action="{{ route('admin.emails.smtp.update') }}" class="space-y-4">
            @csrf
            @method('PUT')
            <div class="grid md:grid-cols-2 gap-4">
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">SMTP Host</label>
                    <input type="text" name="smtp_host" value="{{ old('smtp_host', $smtp['host'] ?? 'smtp.gmail.com') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">SMTP Port</label>
                    <input type="number" name="smtp_port" value="{{ old('smtp_port', $smtp['port'] ?? 587) }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Username</label>
                    <input type="text" name="smtp_username" value="{{ old('smtp_username', $smtp['username'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Password</label>
                    <input type="password" name="smtp_password" value="{{ old('smtp_password', $smtp['password'] ?? '') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">From Name</label>
                    <input type="text" name="from_name" value="{{ old('from_name', $smtp['from_name'] ?? 'BazarBD') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">From Address</label>
                    <input type="email" name="from_address" value="{{ old('from_address', $smtp['from_address'] ?? 'noreply@bazarbd.com') }}" class="w-full border rounded-lg px-4 py-2.5">
                </div>
                <div>
                    <label class="block text-sm font-medium text-gray-700 mb-1">Encryption</label>
                    <select name="smtp_encryption" class="w-full border rounded-lg px-4 py-2.5">
                        <option value="tls" {{ old('smtp_encryption', $smtp['encryption'] ?? 'tls') == 'tls' ? 'selected' : '' }}>TLS</option>
                        <option value="ssl" {{ old('smtp_encryption', $smtp['encryption'] ?? '') == 'ssl' ? 'selected' : '' }}>SSL</option>
                        <option value="" {{ old('smtp_encryption', $smtp['encryption'] ?? '') == '' ? 'selected' : '' }}>None</option>
                    </select>
                </div>
            </div>
            <div class="flex gap-3">
                <button type="submit" class="bg-indigo-600 text-white px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-700 transition">Save SMTP</button>
                <button type="button" onclick="testEmail()" class="border border-indigo-600 text-indigo-600 px-6 py-2.5 rounded-lg text-sm font-semibold hover:bg-indigo-50 transition">Send Test Email</button>
            </div>
        </form>
    </div>

    <!-- Email Templates List -->
    <div class="bg-white rounded-xl shadow-sm border overflow-hidden" x-data="{ editing: null }">
        <h2 class="font-bold text-gray-800 px-6 pt-6 pb-3">Transactional Email Templates</h2>
        <p class="text-sm text-gray-500 px-6 pb-4">Customize the subject and body of automated emails. Use placeholders like <code class="bg-gray-100 px-1 rounded text-xs">@{{buyer_name}}</code>, <code class="bg-gray-100 px-1 rounded text-xs">@{{order_id}}</code>, <code class="bg-gray-100 px-1 rounded text-xs">@{{vendor_name}}</code>, <code class="bg-gray-100 px-1 rounded text-xs">@{{site_name}}</code>.</p>

        @php
            $templates = $emailTemplates ?? collect([
                (object)['id' => 1, 'key' => 'welcome', 'name' => 'Welcome Email', 'description' => 'Sent when a new user registers', 'subject' => 'Welcome to {{site_name}}!', 'body' => 'Hi {{buyer_name}}, welcome to {{site_name}}! Start shopping from thousands of local vendors across Bangladesh.'],
                (object)['id' => 2, 'key' => 'order_placed', 'name' => 'Order Confirmation', 'description' => 'Sent when an order is placed', 'subject' => 'Order #{{order_id}} Confirmed', 'body' => 'Hi {{buyer_name}}, your order #{{order_id}} has been placed successfully. Total: ৳{{order_total}}.'],
                (object)['id' => 3, 'key' => 'order_shipped', 'name' => 'Order Shipped', 'description' => 'Sent when vendor ships an order', 'subject' => 'Order #{{order_id}} Shipped!', 'body' => 'Hi {{buyer_name}}, your order #{{order_id}} has been shipped via {{courier_name}}. Tracking: {{tracking_number}}.'],
                (object)['id' => 4, 'key' => 'order_delivered', 'name' => 'Order Delivered', 'description' => 'Sent when order is delivered', 'subject' => 'Order #{{order_id}} Delivered', 'body' => 'Hi {{buyer_name}}, your order #{{order_id}} has been delivered. Please leave a review!'],
                (object)['id' => 5, 'key' => 'vendor_welcome', 'name' => 'Vendor Welcome', 'description' => 'Sent when vendor account is approved', 'subject' => 'Your {{site_name}} Vendor Account is Approved!', 'body' => 'Hi {{vendor_name}}, congratulations! Your vendor account on {{site_name}} has been approved. Start listing your products now.'],
                (object)['id' => 6, 'key' => 'vendor_new_order', 'name' => 'Vendor New Order', 'description' => 'Sent to vendor when they receive an order', 'subject' => 'New Order #{{order_id}} Received', 'body' => 'Hi {{vendor_name}}, you have received a new order #{{order_id}}. Amount: ৳{{order_total}}. Please process it promptly.'],
                (object)['id' => 7, 'key' => 'payout_processed', 'name' => 'Payout Processed', 'description' => 'Sent when a vendor payout is processed', 'subject' => 'Payout of ৳{{payout_amount}} Processed', 'body' => 'Hi {{vendor_name}}, your payout of ৳{{payout_amount}} has been processed to your {{payment_method}} account.'],
                (object)['id' => 8, 'key' => 'password_reset', 'name' => 'Password Reset', 'description' => 'Sent when user requests password reset', 'subject' => 'Reset Your {{site_name}} Password', 'body' => 'Hi {{buyer_name}}, click the link below to reset your password. This link expires in 60 minutes. {{reset_link}}'],
                (object)['id' => 9, 'key' => 'otp_verification', 'name' => 'OTP Verification', 'description' => 'Sent for phone/email verification', 'subject' => 'Your {{site_name}} Verification Code', 'body' => 'Hi {{buyer_name}}, your verification code is: {{otp_code}}. This code expires in 10 minutes.'],
                (object)['id' => 10, 'key' => 'review_reminder', 'name' => 'Review Reminder', 'description' => 'Sent 7 days after delivery', 'subject' => 'How was your order from {{vendor_name}}?', 'body' => 'Hi {{buyer_name}}, you received your order from {{vendor_name}} recently. Share your experience and help other shoppers!'],
            ]);
        @endphp

        <div class="divide-y">
            @foreach($templates as $tpl)
            <div class="px-6 py-4">
                <div class="flex items-start justify-between">
                    <div class="flex-1">
                        <div class="flex items-center gap-2">
                            <h3 class="font-semibold text-sm text-gray-800">{{ $tpl->name }}</h3>
                            <span class="px-2 py-0.5 rounded text-xs bg-gray-100 text-gray-500 font-mono">{{ $tpl->key }}</span>
                        </div>
                        <p class="text-xs text-gray-400 mt-0.5">{{ $tpl->description }}</p>
                    </div>
                    <button @click="editing = editing === {{ $tpl->id }} ? null : {{ $tpl->id }}" class="text-sm text-indigo-600 hover:underline">Edit</button>
                </div>

                <div x-show="editing === {{ $tpl->id }}" x-cloak class="mt-4">
                    <form method="POST" action="{{ route('admin.emails.update', $tpl->id) }}" class="space-y-3">
                        @csrf
                        @method('PUT')
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Subject</label>
                            <input type="text" name="subject" value="{{ old('subject', $tpl->subject) }}" class="w-full border rounded-lg px-3 py-2 text-sm">
                        </div>
                        <div>
                            <label class="block text-xs text-gray-500 mb-1">Body (HTML supported)</label>
                            <textarea name="body" rows="6" class="w-full border rounded-lg px-3 py-2 text-sm font-mono">{{ old('body', $tpl->body) }}</textarea>
                        </div>
                        <div class="flex gap-2">
                            <button type="submit" class="bg-indigo-600 text-white px-4 py-2 rounded-lg text-sm hover:bg-indigo-700 transition">Save Template</button>
                            <button type="button" @click="editing = null" class="text-sm text-gray-500 hover:underline px-4 py-2">Cancel</button>
                        </div>
                    </form>
                </div>
            </div>
            @endforeach
        </div>
    </div>
</div>

<script>
function testEmail() {
    const email = prompt('Enter email address for test:');
    if (!email) return;

    fetch('{{ route("admin.emails.test") }}', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
            'X-CSRF-TOKEN': '{{ csrf_token() }}'
        },
        body: JSON.stringify({ email: email })
    })
    .then(r => r.json())
    .then(data => alert(data.message || 'Test email sent!'))
    .catch(() => alert('Failed to send test email.'));
}
</script>
@endsection
