/*
Template:  Zmagazine - Magazine HTML Template
Author: nilArtStudio
Version: 1
Design and Developed by: Nilartstudio
NOTE: If you have any note put here. 

*/
/*================================================
[  Table of contents  ]
================================================
  01. jQuery MeanMenu
  02. wow js active
  03. scrollUp jquery active 

 
======================================
[ End table content ]
======================================*/


(function($) {
    'use strict';



  $('#header').headroom();


    /*-------------------------------------------
      01. Responsive menu
    --------------------------------------------- */

    $('.navbar-toggle').on('click', function() {
        $('body').addClass('mobil-menu-activted');
    });
    $('ul#ns-res-nav li a').on('click', function() {
        $('.navbar-collapse').removeClass('in');
    });

    /*-------------------------------------------
      02. wow js active
    --------------------------------------------- */
    new WOW().init();


    /*-------------------------------------------
      03. scrollUp jquery active
    --------------------------------------------- */
    $.scrollUp({
        scrollText: '<i class="fa fa-angle-up"></i>',
        easingType: 'linear',
        scrollSpeed: 900,
        animation: 'slide'
    });


  /*--------------------------
    jQuery smooth scroll
  ---------------------------- */ 
  $('li.smoot-menu a').on('click', function (event) {
    var $anchor = $(this);
    var headerH = '75';
    $('html, body').stop().animate({
      scrollTop: $($anchor.attr('href')).offset().top - headerH + "px"
    }, 1200, 'easeInOutExpo');

    event.preventDefault();
  });


/*----------------------------
    counterUp
------------------------------ */
  $('.counter').counterUp({
      delay: 10,
      time: 1000
  });


/*-------------------------------------------
  05. Portfolio  masonry 
  --------------------------------------------- */ 
  var $container = $('.demo-area');
    $('.demo-wrap').imagesLoaded( function() {
      $container.isotope({
          itemSelector: '.single-demo',
          filter: '*',
          transitionDuration: '0.7s',
          masonry: {
              columnWidth: '.single-demo:not(.wide)'
          }
        });
    });
    // filter items on button click
    $('#cx-filters').on('click', 'li', function () {
        var filterValue = $(this).attr('data-filter');
        $container.isotope({ filter: filterValue });
    });
    
    // change is-checked class on buttons
    $('#cx-filters li').on('click', function () {
        $('#cx-filters li').removeClass('is-checked');
        $(this).addClass('is-checked');
        var selector = $(this).attr('data-filter');
        $container.isotope({ filter: selector });
        return false;
    });



})(jQuery);


