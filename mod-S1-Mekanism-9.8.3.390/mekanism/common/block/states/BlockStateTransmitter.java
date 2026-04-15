// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block.states;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import java.util.Locale;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.IStringSerializable;
import net.minecraft.block.Block;
import mekanism.common.block.property.PropertyConnection;
import mekanism.common.block.property.PropertyColor;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.common.property.IUnlistedProperty;
import net.minecraft.block.properties.IProperty;
import mekanism.common.block.BlockTransmitter;
import mekanism.common.tier.BaseTier;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraftforge.common.property.ExtendedBlockState;

public class BlockStateTransmitter extends ExtendedBlockState
{
    public static final PropertyEnum<TransmitterType> typeProperty;
    public static final PropertyEnum<BaseTier> tierProperty;
    
    public BlockStateTransmitter(final BlockTransmitter block) {
        super((Block)block, new IProperty[] { (IProperty)BlockStateTransmitter.typeProperty, (IProperty)BlockStateTransmitter.tierProperty }, new IUnlistedProperty[] { (IUnlistedProperty)OBJModel.OBJProperty.INSTANCE, (IUnlistedProperty)PropertyColor.INSTANCE, (IUnlistedProperty)PropertyConnection.INSTANCE });
    }
    
    static {
        typeProperty = PropertyEnum.func_177709_a("type", (Class)TransmitterType.class);
        tierProperty = PropertyEnum.func_177709_a("tier", (Class)BaseTier.class);
    }
    
    public enum TransmitterType implements IStringSerializable
    {
        UNIVERSAL_CABLE("UniversalCable", Size.SMALL, TransmissionType.ENERGY, false, true), 
        MECHANICAL_PIPE("MechanicalPipe", Size.LARGE, TransmissionType.FLUID, false, true), 
        PRESSURIZED_TUBE("PressurizedTube", Size.SMALL, TransmissionType.GAS, false, true), 
        LOGISTICAL_TRANSPORTER("LogisticalTransporter", Size.LARGE, TransmissionType.ITEM, true, true), 
        RESTRICTIVE_TRANSPORTER("RestrictiveTransporter", Size.LARGE, TransmissionType.ITEM, false, false), 
        DIVERSION_TRANSPORTER("DiversionTransporter", Size.LARGE, TransmissionType.ITEM, true, false), 
        THERMODYNAMIC_CONDUCTOR("ThermodynamicConductor", Size.SMALL, TransmissionType.HEAT, false, true);
        
        private String unlocalizedName;
        private Size size;
        private TransmissionType transmissionType;
        private boolean transparencyRender;
        private boolean tiers;
        
        private TransmitterType(final String name, final Size s, final TransmissionType type, final boolean transparency, final boolean b) {
            this.unlocalizedName = name;
            this.size = s;
            this.transmissionType = type;
            this.transparencyRender = transparency;
            this.tiers = b;
        }
        
        public static TransmitterType get(final int meta) {
            return values()[meta];
        }
        
        public String func_176610_l() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        public String getTranslationKey() {
            return this.unlocalizedName;
        }
        
        public Size getSize() {
            return this.size;
        }
        
        public boolean hasTransparency() {
            return this.transparencyRender;
        }
        
        public TransmissionType getTransmission() {
            return this.transmissionType;
        }
        
        public boolean hasTiers() {
            return this.tiers;
        }
        
        public enum Size
        {
            SMALL(6), 
            LARGE(8);
            
            public int centerSize;
            
            private Size(final int size) {
                this.centerSize = size;
            }
        }
    }
    
    public static class TransmitterStateMapper extends StateMapperBase
    {
        @Nonnull
        protected ModelResourceLocation func_178132_a(@Nonnull final IBlockState state) {
            final BlockTransmitter block = (BlockTransmitter)state.func_177230_c();
            final TransmitterType type = (TransmitterType)state.func_177229_b((IProperty)BlockStateTransmitter.typeProperty);
            final StringBuilder builder = new StringBuilder();
            String nameOverride = null;
            if (type.tiers) {
                BaseTier tier = (BaseTier)state.func_177229_b((IProperty)BlockStateTransmitter.tierProperty);
                if (tier == BaseTier.CREATIVE) {
                    tier = BaseTier.ULTIMATE;
                }
                nameOverride = type.func_176610_l() + "_" + tier.func_176610_l();
            }
            if (builder.length() == 0) {
                builder.append("normal");
            }
            final ResourceLocation baseLocation = new ResourceLocation("mekanism", (nameOverride != null) ? nameOverride : type.func_176610_l());
            return new ModelResourceLocation(baseLocation, builder.toString());
        }
    }
}
