package net.ei3.volumeconfigcc;

import java.util.List;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

public class Config {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.DoubleValue maxSpeakerVolume;

    static {
        BUILDER.push("speaker_settings");

        maxSpeakerVolume = BUILDER
                .defineInRange("maxVolume", 10.0, 0.0, 1000.0);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
