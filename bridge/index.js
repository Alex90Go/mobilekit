/**
 * MobileKit JS bridge (2016).
 *
 * Hybrid screens call MobileKit.call(method, args, cb).
 * Android injects window.MobileKitNative with a single
 * method that takes JSON; the JS side wraps it in a
 * Promise (2017: promises came from the hybrid template,
 * in 2016 this was callback-based).
 */
(function (global) {
  "use strict";

  var seq = 0;
  var pending = {};

  function native(payload) {
    // Android side: eval this file's companion in the
    // webview, post to native, native answers with
    // MobileKit._reply(id, json).
    if (global.MobileKitNative) {
      global.MobileKitNative.call(JSON.stringify(payload));
    }
  }

  global.MobileKit = {
    call: function (method, args, cb) {
      var id = ++seq;
      pending[id] = cb;
      native({ id: id, method: method, args: args });
    },
    _reply: function (id, json) {
      var cb = pending[id];
      if (!cb) return;
      delete pending[id];
      try {
        cb(JSON.parse(json));
      } catch (e) {
        cb(null);
      }
    }
  };
})(window);
