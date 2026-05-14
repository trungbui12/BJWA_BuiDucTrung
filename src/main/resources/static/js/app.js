$(document).ready(function () {

    /*
    ============================
        AUTO HIDE ALERT
    ============================
    */

    setTimeout(function () {

        $(".alert").fadeOut("slow");

    }, 3000);


    /*
    ============================
        INPUT ANIMATION
    ============================
    */

    $(".custom-input").focus(function () {

        $(this).parent().find("label")
            .addClass("active");

    });


    /*
    ============================
        DELETE CONFIRM
    ============================
    */

    $(".btn-remove").click(function (e) {

        let confirmDelete = confirm(
            "Are you sure you want to delete this employee?"
        );

        if (!confirmDelete) {

            e.preventDefault();

        }

    });


    /*
    ============================
        SEARCH EFFECT
    ============================
    */

    $(".search-input").keyup(function () {

        let value = $(this).val().toLowerCase();

        $("table tbody tr").filter(function () {

            $(this).toggle(
                $(this).text()
                    .toLowerCase()
                    .indexOf(value) > -1
            );

        });

    });


    /*
    ============================
        BUTTON LOADING EFFECT
    ============================
    */

    $("form").submit(function () {

        let btn = $(".btn-add");

        btn.html(`
            <span class="spinner-border spinner-border-sm"></span>
            Processing...
        `);

        btn.prop("disabled", true);

    });

});