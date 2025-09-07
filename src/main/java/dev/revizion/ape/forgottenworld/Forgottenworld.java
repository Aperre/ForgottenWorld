package dev.revizion.ape.forgottenworld;

import dev.revizion.ape.forgottenworld.dimension.TheForgottenWorldChunkGenerator;
import net.fabricmc.api.ModInitializer;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Forgottenworld implements ModInitializer {

    public static final String MOD_ID = "forgottenworld";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final RegistryKey<DimensionOptions> DIMENSION_KEY = RegistryKey.of(RegistryKeys.DIMENSION, Identifier.of(Forgottenworld.MOD_ID, "the_forgotten_world"));
    private static final RegistryKey<DimensionType> DIMENSION_TYPE = RegistryKey.of(RegistryKeys.DIMENSION_TYPE, Identifier.of(Forgottenworld.MOD_ID, "the_forgotten_world_type"));

    @Override
    public void onInitialize() {
        Registry.register(Registries.CHUNK_GENERATOR, Identifier.of(Forgottenworld.MOD_ID, "the_forgotten_world"), TheForgottenWorldChunkGenerator.CODEC);
    }
}
