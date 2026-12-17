package com.braintreepayments.buildlogic

/**
 * Settings that a module can configure for Maven publishing, using a
 * {@code popupBridgePublishing { ... }} block in its {@code build.gradle}.
 */
class PopupBridgePublishingExtension {
    /** Maven artifactId and POM name, e.g. "popup-bridge". */
    String name
    String description
    String groupId = 'com.braintreepayments.api'
}
