import java.io.File

data class Patient(
    var id: Int,
    var name: String,
    var disease: String,
    var admitted: Boolean
)

fun main() {
    while (true) {
        println("\n====================================")
        println("   HOSPITAL MANAGEMENT SYSTEM")
        println("====================================")
        println("1. Add Patient")
        println("2. View Patients")
        println("3. Search Patient")
        println("4. Admit Patient")
        println("5. Discharge Patient")
        println("6. Delete Patient")
        println("7. Update Patient")
        println("8. Exit")
        print("Enter choice: ")

        when (readLine()?.toIntOrNull()) {
            1 -> addPatient()
            2 -> viewPatients()
            3 -> searchPatient()
            4 -> admitPatient()
            5 -> dischargePatient()
            6 -> deletePatient()
            7 -> updatePatient()
            8 -> {
                println("Exiting...")
                return
            }
            else -> println("Invalid choice!")
        }
    }
}

// ADD PATIENT
fun addPatient() {
    val file = File("patients.txt")

    print("Enter Patient ID: ")
    val id = readLine()!!.toInt()

    print("Enter Patient Name: ")
    val name = readLine()!!

    print("Enter Disease: ")
    val disease = readLine()!!

    file.appendText("$id|$name|$disease|false\n")
    println("Patient Added Successfully!")
}

// VIEW PATIENTS
fun viewPatients() {
    val file = File("patients.txt")

    if (!file.exists()) {
        println("No patients found!")
        return
    }

    println("\n--- Patient List ---")

    file.forEachLine {
        val parts = it.split("|")
        if (parts.size == 4) {
            println("ID: ${parts[0]} | Name: ${parts[1]} | Disease: ${parts[2]} | ${if (parts[3].toBoolean()) "Admitted" else "Not Admitted"}")
        }
    }
}

// SEARCH PATIENT
fun searchPatient() {
    val file = File("patients.txt")

    print("Enter Patient ID to search: ")
    val id = readLine()!!.toInt()

    var found = false

    file.forEachLine {
        val parts = it.split("|")
        if (parts[0].toInt() == id) {
            println("Found: ${parts[1]} | ${parts[2]} | ${if (parts[3].toBoolean()) "Admitted" else "Not Admitted"}")
            found = true
        }
    }

    if (!found) println("Patient not found!")
}

// ADMIT PATIENT
fun admitPatient() {
    val file = File("patients.txt")
    val temp = File("temp.txt")

    print("Enter Patient ID to admit: ")
    val id = readLine()!!.toInt()

    file.forEachLine {
        val parts = it.split("|")
        var admitted = parts[3].toBoolean()

        if (parts[0].toInt() == id && !admitted) {
            admitted = true
            println("Patient Admitted!")
        }

        temp.appendText("${parts[0]}|${parts[1]}|${parts[2]}|$admitted\n")
    }

    file.delete()
    temp.renameTo(file)
}

// DISCHARGE PATIENT
fun dischargePatient() {
    val file = File("patients.txt")
    val temp = File("temp.txt")

    print("Enter Patient ID to discharge: ")
    val id = readLine()!!.toInt()

    file.forEachLine {
        val parts = it.split("|")
        var admitted = parts[3].toBoolean()

        if (parts[0].toInt() == id && admitted) {
            admitted = false
            println("Patient Discharged!")
        }

        temp.appendText("${parts[0]}|${parts[1]}|${parts[2]}|$admitted\n")
    }

    file.delete()
    temp.renameTo(file)
}

// DELETE PATIENT
fun deletePatient() {
    val file = File("patients.txt")
    val temp = File("temp.txt")

    print("Enter Patient ID to delete: ")
    val id = readLine()!!.toInt()

    var found = false

    file.forEachLine {
        val parts = it.split("|")

        if (parts[0].toInt() != id) {
            temp.appendText("${parts[0]}|${parts[1]}|${parts[2]}|${parts[3]}\n")
        } else {
            found = true
        }
    }

    file.delete()
    temp.renameTo(file)

    if (found) println("Patient Deleted!")
    else println("Patient not found!")
}

// UPDATE PATIENT
fun updatePatient() {
    val file = File("patients.txt")
    val temp = File("temp.txt")

    print("Enter Patient ID to update: ")
    val id = readLine()!!.toInt()

    var found = false

    file.forEachLine {
        val parts = it.split("|")

        if (parts[0].toInt() == id) {
            print("Enter new name: ")
            val newName = readLine()!!
            print("Enter new disease: ")
            val newDisease = readLine()!!

            temp.appendText("$id|$newName|$newDisease|${parts[3]}\n")
            found = true
            println("Patient Updated!")
        } else {
            temp.appendText("${parts[0]}|${parts[1]}|${parts[2]}|${parts[3]}\n")
        }
    }

    file.delete()
    temp.renameTo(file)

    if (!found) println("Patient not found!")
}