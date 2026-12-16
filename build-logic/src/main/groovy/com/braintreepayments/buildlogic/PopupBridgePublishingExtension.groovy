package com.braintreepayments.buildlogic

/**
 * DSL for {@code popupBridgePublishing { ... }}.
 */
class PopupBridgePublishingExtension {
    /** Maven artifactId and POM name, e.g. "popup-bridge". */
    String name
    /** POM description. */
    String description
    /** Maven groupId. */
    String groupId = 'com.braintreepayments.api'
}
