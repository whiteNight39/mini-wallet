package com.qucoon.miniwallet.repository.database.query

import com.qucoon.miniwallet.utility.constant.PrefixConstant

/**
 * Every SQL statement for one table, as constants. Values are bound by name (:category),
 * never pasted into the string.
 */
object FaqQuery {

    const val READ_ALL = """
        SELECT
            faqid,
            faqquestion,
            faqanswer,
            faqcategory,
            faqorder,
            faqstatus,
            faqcreatedat
        FROM ${PrefixConstant.ENTITY}FAQ
        WHERE faqstatus = 'ACTIVE'
        ORDER BY faqorder ASC, faqid ASC
    """

    const val READ_BY_CATEGORY = """
        SELECT
            faqid,
            faqquestion,
            faqanswer,
            faqcategory,
            faqorder,
            faqstatus,
            faqcreatedat
        FROM ${PrefixConstant.ENTITY}FAQ
        WHERE faqstatus = 'ACTIVE'
        AND faqcategory = :category
        ORDER BY faqorder ASC, faqid ASC
    """

    const val EXISTS_BY_QUESTION = """
        SELECT EXISTS (
            SELECT 1 FROM ${PrefixConstant.ENTITY}FAQ WHERE faqquestion = :question
        )
    """

    const val INSERT = """
        INSERT INTO ${PrefixConstant.ENTITY}FAQ (
            faqquestion,
            faqanswer,
            faqcategory
        ) VALUES (
            :faqQuestion,
            :faqAnswer,
            :faqCategory
        )
        RETURNING
            faqid,
            faqquestion,
            faqanswer,
            faqcategory,
            faqorder,
            faqstatus,
            faqcreatedat
    """
}
