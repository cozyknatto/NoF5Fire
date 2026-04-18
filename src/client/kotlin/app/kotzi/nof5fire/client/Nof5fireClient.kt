package app.kotzi.nof5fire.client

import com.mojang.brigadier.context.CommandContext
import net.fabricmc.api.ClientModInitializer
import net.fabricmc.fabric.api.client.command.v2.ClientCommands.literal
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback
import net.fabricmc.fabric.api.client.command.v2.FabricClientCommandSource
import net.minecraft.network.chat.Component

class Nof5fireClient : ClientModInitializer {

    override fun onInitializeClient() {
        NoF5FireConfig.load()

        ClientCommandRegistrationCallback.EVENT.register { dispatcher, _ ->
            dispatcher.register(
                literal("nof5fire").executes(::toggleCommand)
            )
        }
    }

    private fun toggleCommand(context: CommandContext<FabricClientCommandSource>): Int {
        val enabled = NoF5FireConfig.toggle()
        val message = if (enabled) {
            Component.literal("NoF5Fire enabled - fire hidden in third-person")
        } else {
            Component.literal("NoF5Fire disabled - fire visible in third-person")
        }
        context.source.sendFeedback(message)
        return 1
    }
}
