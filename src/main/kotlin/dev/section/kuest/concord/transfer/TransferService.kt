package dev.section.kuest.concord.transfer

import dev.section.kuest.concord.model.Account

import kotlinx.coroutines.flow.Flow

interface TransferService {
    fun transferAsset(from: Account, to: Account, assetId: String, qty: Double): Flow<TransferStatus>
}
