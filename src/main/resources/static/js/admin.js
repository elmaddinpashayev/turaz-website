// Dil tablari (AZ / EN / RU) ve silme tesdiqi
document.addEventListener('DOMContentLoaded', function () {
  document.querySelectorAll('[data-tabs]').forEach(function (group) {
    var buttons = group.querySelectorAll('.tabs button');
    var panes = group.querySelectorAll('.tabpane');
    buttons.forEach(function (btn, i) {
      btn.addEventListener('click', function () {
        buttons.forEach(function (b) { b.classList.remove('on'); });
        panes.forEach(function (p) { p.classList.remove('on'); });
        btn.classList.add('on');
        if (panes[i]) { panes[i].classList.add('on'); }
      });
    });
  });

  document.querySelectorAll('form[data-confirm]').forEach(function (form) {
    form.addEventListener('submit', function (e) {
      if (!window.confirm(form.getAttribute('data-confirm'))) {
        e.preventDefault();
      }
    });
  });
});
