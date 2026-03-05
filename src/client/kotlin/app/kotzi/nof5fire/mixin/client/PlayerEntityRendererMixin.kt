package app.kotzi.nof5fire.mixin.client

import app.kotzi.nof5fire.client.NoF5FireConfig
import net.minecraft.client.MinecraftClient
import net.minecraft.client.render.entity.PlayerEntityRenderer
import net.minecraft.client.render.entity.state.PlayerEntityRenderState
import net.minecraft.entity.PlayerLikeEntity
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(PlayerEntityRenderer::class)
abstract class PlayerEntityRendererMixin {

    @Inject(method = ["updateRenderState(Lnet/minecraft/entity/PlayerLikeEntity;Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;F)V"], at = [At("TAIL")])
    private fun onUpdateRenderState(
        player: PlayerLikeEntity,
        state: PlayerEntityRenderState,
        tickDelta: Float,
        ci: CallbackInfo
    ) {
        if (!NoF5FireConfig.enabled) return

        val client = MinecraftClient.getInstance()

        if (player === client.player && !client.options.perspective.isFirstPerson) {
            state.onFire = false
        }
    }
}
