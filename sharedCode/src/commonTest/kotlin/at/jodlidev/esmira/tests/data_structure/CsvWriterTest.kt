package at.jodlidev.esmira.tests.data_structure

import at.jodlidev.esmira.sharedCode.data_structure.CsvWriter
import kotlin.test.Test
import kotlin.test.assertEquals

class CsvWriterTest {
    val csvWriter = CsvWriter()

    //tests for individual values (cells)

    @Test
    fun testPureText() {
        assertEquals("\"plainText\"", csvWriter.escapeValue("plainText"))
    }

    @Test
    fun testNumber() {
        assertEquals("\"42\"", csvWriter.escapeValue("42"))
    }

    @Test
    fun testNegativeNumber() {
        assertEquals("\"-418\"", csvWriter.escapeValue("-418"))
    }

    @Test
    fun testDecimalNumber() {
        assertEquals("\"3.5\"", csvWriter.escapeValue("3.5"))
    }

    @Test
    fun testTinyNumber() {
        assertEquals("\"1.616255E-35\"", csvWriter.escapeValue("1.616255E-35"))
    }

    @Test
    fun testStartsWithSafeChar() {
        assertEquals("\"1985-30\"", csvWriter.escapeValue("1985-30"))
    }

    @Test
    fun testFormula() {
        assertEquals("\"'=UNICHAR(9749)\"", csvWriter.escapeValue("=UNICHAR(9749)"))
    }

    @Test
    fun testFormulaStartingWithHyphen() {
        assertEquals("\"'-1+1\"", csvWriter.escapeValue("-1+1"))
    }

    @Test
    fun testHyphen() {
        assertEquals("\"'-\"", csvWriter.escapeValue("-"))
    }

    @Test
    fun testStartsWithPlus() {
        assertEquals("\"'+0\"", csvWriter.escapeValue("+0"))
    }

    @Test
    fun testStartsWithAt() {
        assertEquals("\"'@SUMME(A1)\"", csvWriter.escapeValue("@SUMME(A1)"))
    }

    @Test
    fun testStartsWithTab() {
        assertEquals("\"'\tabc\"", csvWriter.escapeValue("\tabc"))
    }

    @Test
    fun testStartsWithFullwidthEquals() {
        assertEquals("\"'＝UNICHAR(9749)\"", csvWriter.escapeValue("＝UNICHAR(9749)"))
    }

    @Test
    fun testHasSemicolon() {
        assertEquals("\"this is a test ;)\"", csvWriter.escapeValue("this is a test ;)"))
    }

    @Test
    fun testDoublesQuotationMark() {
        assertEquals("\"we belong \"\"together\"", csvWriter.escapeValue("we belong \"together"))
    }

    @Test
    fun testDangerousCharAndQuotationMark() {
        assertEquals("\"'=HYPERLINK(\"\"I'm a link\"\")\"", csvWriter.escapeValue("=HYPERLINK(\"I'm a link\")"))
    }

    @Test
    fun testIsEmptyString() {
        assertEquals("\"\"", csvWriter.escapeValue(""))
    }

    @Test
    fun testIsNull() {
        assertEquals("\"\"", csvWriter.escapeValue(null))
    }

    //tests for whole table

    @Test
    fun testEmptyList() {
        assertEquals("", csvWriter.writeCsv(listOf()))
    }

    @Test
    fun testOneLine() {
        assertEquals("\"a\";\"b\"\n\"1\";\"x\"\n", csvWriter.writeCsv(listOf(mapOf("a" to "1", "b" to "x"))))
    }

    @Test
    fun testSameColumns() {
        assertEquals("\"a\";\"b\"\n\"1\";\"x\"\n\"2\";\"y\"\n", csvWriter.writeCsv(listOf(mapOf("a" to "1", "b" to "x"), mapOf("a" to "2", "b" to "y"))))
    }

    @Test
    fun testDifferentColumns() {
        assertEquals("\"a\";\"b\"\n\"1\";\"\"\n\"\";\"2\"\n", csvWriter.writeCsv(listOf(mapOf("a" to "1"), mapOf("b" to "2"))))
    }

    @Test
    fun testDangerousColumnName() {
        assertEquals("\"'=x\"\n\"1\"\n", csvWriter.writeCsv( listOf(mapOf("=x" to "1"))))
    }

    @Test
    fun testLinebreakWithinValue() {
        assertEquals("\"a\"\n\"two\nlines\"\n", csvWriter.writeCsv( listOf(mapOf("a" to "two\nlines"))))
    }
}