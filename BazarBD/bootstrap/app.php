<?php

use Illuminate\Foundation\Application;
use Illuminate\Foundation\Configuration\Exceptions;
use Illuminate\Foundation\Configuration\Middleware;

return Application::configure(basePath: dirname(__DIR__))
    ->withRouting(
        web: __DIR__.'/../routes/web.php',
        commands: __DIR__.'/../routes/console.php',
        health: '/up',
    )
    ->withMiddleware(function (Middleware $middleware): void {
        $middleware->append(\App\Http\Middleware\SetLocale::class);

        $middleware->alias([
            'is.admin' => \App\Http\Middleware\IsAdmin::class,
            'is.vendor' => \App\Http\Middleware\IsVendor::class,
            'is.approved.vendor' => \App\Http\Middleware\IsApprovedVendor::class,
            'is.buyer' => \App\Http\Middleware\IsBuyer::class,
            'track.product.view' => \App\Http\Middleware\TrackProductView::class,
        ]);
    })
    ->withExceptions(function (Exceptions $exceptions): void {
        //
    })->create();
