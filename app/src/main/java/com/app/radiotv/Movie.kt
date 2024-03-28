package com.app.radiotv

import java.io.Serializable

/**
 * Movie class represents video entity with title, description, image thumbs and video url.
 */
data class Movie(
    var id: Long = 1,
    var title: String? = null,
    var description: String? = null,
    var videoUrl: String? = null,
) : Serializable {
    companion object {
        internal const val serialVersionUID = 727566175075960653L
    }
}