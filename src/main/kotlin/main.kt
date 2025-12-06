fun main() {
    val commissionPercent = 0.75
    val minCommission = 35

    val amount = 200
    val commission = amount * commissionPercent / 100
    val finalCommission = if (commission < minCommission) minCommission else commission

    println(finalCommission)
}