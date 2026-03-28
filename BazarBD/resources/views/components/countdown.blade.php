@props(['endsAt'])

<div x-data="countdown('{{ $endsAt }}')" x-init="start()" class="flex items-center gap-2">
    <div class="flex items-center gap-1">
        <div class="bg-red-600 text-white text-center rounded px-2 py-1 min-w-[2.5rem]">
            <span x-text="days" class="text-lg font-bold block leading-tight">00</span>
            <span class="text-[9px] uppercase tracking-wider">Days</span>
        </div>
        <span class="text-red-500 font-bold text-lg">:</span>
        <div class="bg-red-600 text-white text-center rounded px-2 py-1 min-w-[2.5rem]">
            <span x-text="hours" class="text-lg font-bold block leading-tight">00</span>
            <span class="text-[9px] uppercase tracking-wider">Hrs</span>
        </div>
        <span class="text-red-500 font-bold text-lg">:</span>
        <div class="bg-red-600 text-white text-center rounded px-2 py-1 min-w-[2.5rem]">
            <span x-text="minutes" class="text-lg font-bold block leading-tight">00</span>
            <span class="text-[9px] uppercase tracking-wider">Min</span>
        </div>
        <span class="text-red-500 font-bold text-lg">:</span>
        <div class="bg-red-600 text-white text-center rounded px-2 py-1 min-w-[2.5rem]">
            <span x-text="seconds" class="text-lg font-bold block leading-tight">00</span>
            <span class="text-[9px] uppercase tracking-wider">Sec</span>
        </div>
    </div>
</div>

<script>
    function countdown(endDate) {
        return {
            days: '00',
            hours: '00',
            minutes: '00',
            seconds: '00',
            interval: null,
            start() {
                this.update();
                this.interval = setInterval(() => this.update(), 1000);
            },
            update() {
                const end = new Date(endDate).getTime();
                const now = new Date().getTime();
                const diff = end - now;

                if (diff <= 0) {
                    this.days = '00';
                    this.hours = '00';
                    this.minutes = '00';
                    this.seconds = '00';
                    if (this.interval) clearInterval(this.interval);
                    return;
                }

                this.days = String(Math.floor(diff / (1000 * 60 * 60 * 24))).padStart(2, '0');
                this.hours = String(Math.floor((diff % (1000 * 60 * 60 * 24)) / (1000 * 60 * 60))).padStart(2, '0');
                this.minutes = String(Math.floor((diff % (1000 * 60 * 60)) / (1000 * 60))).padStart(2, '0');
                this.seconds = String(Math.floor((diff % (1000 * 60)) / 1000)).padStart(2, '0');
            },
            destroy() {
                if (this.interval) clearInterval(this.interval);
            }
        }
    }
</script>
