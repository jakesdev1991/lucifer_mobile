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
    private val SHIZUKU_FLAG get() = AppConfig.PRIVILEGE_SHIZUKU_ENABLED
    private val OWNER_FLAG get() = AppConfig.PRIVILEGE_OWNER_ENABLED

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
