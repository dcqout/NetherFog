package dcq.nonf_mixin;

import dcq.nonf.NetherFogRemovedClient;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.world.level.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AtmosphericFogEnvironment.class)
public class AtmMix {

    @Inject(method = "setupFog", at = @At("HEAD"), cancellable = true)
    public void removeFog(FogData a, Camera b, ClientLevel c, float d, DeltaTracker e, CallbackInfo f) {
        if (NetherFogRemovedClient.mode == 0 && c.dimensionType().cardinalLightType() == DimensionType.CardinalLightType.NETHER) {
            a.environmentalStart = Float.MAX_VALUE;
            a.environmentalEnd = Float.MAX_VALUE;
            a.skyEnd = Float.MAX_VALUE;
            a.cloudEnd = Float.MAX_VALUE;
            f.cancel();
        }
    }
}
