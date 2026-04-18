package app.kotzi.nof5fire.mixin.client

import app.kotzi.nof5fire.client.NoF5FireConfig
import net.minecraft.client.CameraType
import net.minecraft.client.Minecraft
import net.minecraft.client.renderer.entity.player.AvatarRenderer
import net.minecraft.client.renderer.entity.state.AvatarRenderState
import net.minecraft.world.entity.Avatar
import org.spongepowered.asm.mixin.Mixin
import org.spongepowered.asm.mixin.injection.At
import org.spongepowered.asm.mixin.injection.Inject
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo

@Mixin(AvatarRenderer::class)
abstract class PlayerEntityRendererMixin {

    @Inject(method = ["extractRenderState(Lnet/minecraft/world/entity/Avatar;Lnet/minecraft/client/renderer/entity/state/AvatarRenderState;F)V"], at = [At("TAIL")])
    private fun onExtractRenderState(
        player: Avatar,
        state: AvatarRenderState,
        tickDelta: Float,
        ci: CallbackInfo
    ) {
        if (!NoF5FireConfig.enabled) return

        val client = Minecraft.getInstance()

        if (player === client.player && client.options.cameraType != CameraType.FIRST_PERSON) {
            state.displayFireAnimation = false
        }
    }
}
