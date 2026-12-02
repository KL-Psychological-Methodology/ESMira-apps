package at.jodlidev.esmira.sharedCode.data_structure

class CsvWriter {

    fun escapeValue(value: String?): String {
        if(value == null || value.isEmpty()) {
            return "\"\""
        }

        var newValue = value

        val isNumber = value.matches(Regex("^-?\\d+(\\.\\d+)?([eE][-+]?\\d+)?$"))
        val startsWithDangerousCharacter = (listOf('=', '+', '-', '@', '\t', '\r', '\n', '＝', '＋', '－', '＠').contains(value.first()))

        if(!isNumber && startsWithDangerousCharacter) {
            newValue = "'" + value
        }

        newValue = newValue.replace("\"", "\"\"")

        val safeValue = '"' + newValue + '"'

        return safeValue
    }

    fun writeCsv(dataList: List<Map<String, String?>>): String {
        if(dataList.isEmpty()) {
            return ""
        }

        val columns = mutableListOf<String>()

        for(line in dataList) {
            for(key in line.keys) {
                if (columns.contains(key)) {
                    continue
                }
                columns.add(key)
            }
        }

        val csv = buildString {
            val safeColumnNames = columns.joinToString(";") {escapeValue(it)}
            appendLine(safeColumnNames)
            for (line in dataList) {
                val safeLine = columns.joinToString(";") {escapeValue(line[it])}
                appendLine(safeLine)
            }
        }
        return csv
    }
}