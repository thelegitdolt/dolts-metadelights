package com.dolthhaven.doltmetadelights.common.fluid;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;

public class TintedFluidType extends FluidType {
    public static final ResourceLocation FLUID_STILL_TEXTURE = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_still");
    public static final ResourceLocation FLUID_FLOWING_TEXTURE = ResourceLocation.fromNamespaceAndPath("minecraft", "block/water_flow");
    private final int tintColor;

    public TintedFluidType(int tintColor) {
        super(Properties.create().sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL).sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY).sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH));
        this.tintColor = tintColor;
    }

    public void initClient(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            public ResourceLocation getStillTexture() {
                return FLUID_STILL_TEXTURE;
            }

            @Override
            public ResourceLocation getFlowingTexture() {
                return FLUID_FLOWING_TEXTURE;
            }

            @Override
            public int getTintColor() {
                return TintedFluidType.this.tintColor;
            }
        }, this);
    }
}
