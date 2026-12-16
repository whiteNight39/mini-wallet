package com.qucoon.miniwallet.config

import org.springframework.boot.context.properties.ConfigurationProperties

/**
 * Settings read from application-dev.properties (local, never committed).
 * New setting: add a field to a class here, and the key to application-example.properties.
 */
@ConfigurationProperties(prefix = "datasource")
data class DatasourceProperties(
    val url: String,
    val username: String,
    val password: String,
    val driverClassName: String = "org.postgresql.Driver",
    val maximumPoolSize: Int = 10,
)
