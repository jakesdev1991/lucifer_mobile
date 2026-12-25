package com.lucifer.mobile.privilege

import android.content.Context
import com.lucifer.mobile.config.AppConfig

/**
 * Owner enablement toggles for privileged providers. Default OFF: installing
 * Shizuku/Dhizuku or provisioning device-owner grants capability, but Lucifer
 * does not use it for state-changing ops until the owner flips the toggle in
 * Settings. Read-only inspection stays available so status is always honest.
 * One-tap enable in Settings flips these as part of the same tap.
 */
object PrivilegeGate {
    const val SHIZUKU_FLAG = "config/privilege_shizuku_enabled.txt"
    const val OWNER_FLAG = "config/privilege_owner_enabled.txt"

    fun shizukuEnabled(context: Context): Boolean = AppConfig.readFlag(context, SHIZUKU_FLAG, false)
    fun ownerEnabled(context: Context): Boolean = AppConfig.readFlag(context, OWNER_FLAG, false)

    fun setShizukuEnabled(context: Context, on: Boolean): Boolean =
        AppConfig.writeFlag(context, SHIZUKU_FLAG, on)

    fun setOwnerEnabled(context: Context, on: Boolean): Boolean =
        AppConfig.writeFlag(context, OWNER_FLAG, on)

    /** Null when the op may proceed; otherwise the plain refusal to show. */
    fun refusal(context: Context, op: PrivilegeOp): String? {
        if (op.risk == Risk.LOW) return null
        val plan = PrivilegeCommands.plan(op)
        return if (plan.ownerCall) {
            if (ownerEnabled(context)) null
            else "Device-owner actions are off. One tap on ENABLE in Settings → Dhizuku / Device Owner turns them on."
        } else {
            if (shizukuEnabled(context)) null
            else "Shizuku actions are off. One tap on ENABLE in Settings → Shizuku turns them on."
        }
    }
}
