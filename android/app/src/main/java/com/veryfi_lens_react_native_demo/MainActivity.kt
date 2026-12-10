package com.veryfi_lens_react_native_demo

import com.facebook.react.ReactActivity
import com.facebook.react.ReactActivityDelegate
import com.facebook.react.defaults.DefaultReactActivityDelegate

class MainActivity : ReactActivity() {

  /**
   * Returns the name of the main component registered from JavaScript. This is used to schedule
   * rendering of the component.
   */
  override fun getMainComponentName(): String = "veryfi_lens_react_native_demo"

  /**
   * Returns the instance of the [ReactActivityDelegate]. New Architecture is always enabled
   * since React Native 0.82, so the delegate no longer takes a Fabric flag.
   */
  override fun createReactActivityDelegate(): ReactActivityDelegate =
      DefaultReactActivityDelegate(this, mainComponentName)
}
