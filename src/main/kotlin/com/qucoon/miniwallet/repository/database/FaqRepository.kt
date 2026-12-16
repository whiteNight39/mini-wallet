package com.qucoon.miniwallet.repository.database

import com.qucoon.miniwallet.model.entity.Faq
import com.qucoon.miniwallet.repository.database.query.FaqQuery
import org.jdbi.v3.core.Jdbi
import org.jdbi.v3.core.kotlin.mapTo
import org.springframework.stereotype.Repository

/** What the service can ask of the database. The SQL itself is in FaqQuery. */
interface FaqRepository {
    fun readAll(): List<Faq>
    fun readByCategory(category: String): List<Faq>
    fun existsByQuestion(question: String): Boolean
    fun create(faq: Faq): Faq
}

@Repository
class FaqRepositoryImpl(
    private val jdbi: Jdbi,
) : FaqRepository {

    override fun readAll(): List<Faq> {
        return jdbi.withHandle<List<Faq>, Exception> { handle ->
            handle.createQuery(FaqQuery.READ_ALL)
                .mapTo<Faq>()
                .list()
        }
    }

    override fun readByCategory(category: String): List<Faq> {
        return jdbi.withHandle<List<Faq>, Exception> { handle ->
            handle.createQuery(FaqQuery.READ_BY_CATEGORY)
                .bind("category", category.uppercase())
                .mapTo<Faq>()
                .list()
        }
    }

    override fun existsByQuestion(question: String): Boolean {
        return jdbi.withHandle<Boolean, Exception> { handle ->
            handle.createQuery(FaqQuery.EXISTS_BY_QUESTION)
                .bind("question", question)
                .mapTo<Boolean>()
                .one()
        }
    }

    override fun create(faq: Faq): Faq {
        return jdbi.withHandle<Faq, Exception> { handle ->
            handle.createQuery(FaqQuery.INSERT)
                .bindBean(faq)
                .mapTo<Faq>()
                .one()
        }
    }
}
