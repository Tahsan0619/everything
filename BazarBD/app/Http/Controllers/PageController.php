<?php

namespace App\Http\Controllers;

use Illuminate\Http\Request;

class PageController extends Controller
{
    public function about()
    {
        return view('public.about');
    }

    public function contact()
    {
        return view('public.contact');
    }

    public function terms()
    {
        return view('public.terms');
    }

    public function privacy()
    {
        return view('public.privacy');
    }

    public function returnPolicy()
    {
        return view('public.return-policy');
    }

    public function faq()
    {
        return view('public.faq');
    }

    public function sitemap()
    {
        return view('public.sitemap');
    }
}
