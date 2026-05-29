package net.ei3.volumeconfigcc.mixin;

import dan200.computercraft.shared.peripheral.speaker.SpeakerPeripheral;
import net.ei3.volumeconfigcc.Config;
import net.minecraft.util.Mth;
import net.neoforged.fml.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(SpeakerPeripheral.class)
public class SpeakerMixin {
    @Overwrite
    public static double clampVolume(double volume) {
        double maxVolume = Config.maxSpeakerVolume.get();

        return Mth.clamp(volume, 0.0, maxVolume);
    }
}
