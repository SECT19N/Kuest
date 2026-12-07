package dev.section.kuest.concord.transfer

sealed class TransferStatus {
    data class Pending(val etaSeconds: Int) : TransferStatus()
    data class Completed(val received: Double) : TransferStatus()
    data class Failed(val reason: String) : TransferStatus()
}
