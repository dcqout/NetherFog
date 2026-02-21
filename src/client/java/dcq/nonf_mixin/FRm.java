package dcq.nonf_mixin;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import dcq.nonf.NetherFogRemovedClient;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public class FRm {
    @Shadow private static boolean fogEnabled;
    @Inject(method = "getBuffer", at = @At("HEAD"))
    public void setB(FogRenderer.FogMode a, CallbackInfoReturnable<GpuBufferSlice> b) {
        if (NetherFogRemovedClient.mode == 1) { fogEnabled = false; } else { fogEnabled = true; }
    }
}