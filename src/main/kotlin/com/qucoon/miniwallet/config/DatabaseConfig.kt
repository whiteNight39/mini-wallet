package com.qucoon.miniwallet.config

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jdbi.v3.core.Jdbi
import org.jdbi.v3.core.kotlin.KotlinPlugin
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import javax.sql.DataSource

@Configuration
@EnableConfigurationProperties(DatasourceProperties::class)
class DatabaseConfig(
    private val datasourceProperties: DatasourceProperties,
) {

    @Bean
    fun dataSource(): DataSource {
        val hikariConfig = HikariConfig().apply {
            jdbcUrl = datasourceProperties.url
            username = datasourceProperties.username
            password = datasourceProperties.password
            driverClassName = datasourceProperties.driverClassName
            maximumPoolSize = datasourceProperties.maximumPoolSize
            poolName = "MiniWalletHikariPool"
        }
        return HikariDataSource(hikariConfig)
    }

    /** JDBI runs the SQL in repository/database/query and maps rows to model/entity classes. */
    @Bean
    fun jdbi(dataSource: DataSource): Jdbi =
        Jdbi.create(dataSource).apply {
            installPlugin(KotlinPlugin())
        }
}
