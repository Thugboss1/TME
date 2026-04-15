// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import java.util.Collection;
import net.minecraft.potion.PotionType;
import java.util.Iterator;
import net.minecraft.init.PotionTypes;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.potion.PotionUtils;
import net.minecraft.network.datasync.DataParameter;
import java.io.IOException;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.PacketBuffer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.FluidStack;
import com.google.common.base.Optional;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraftforge.fluids.Fluid;

public class IEFluid extends Fluid
{
    public static final DataSerializer<Optional<FluidStack>> OPTIONAL_FLUID_STACK;
    
    public IEFluid(final String fluidName, final ResourceLocation still, final ResourceLocation flowing) {
        super(fluidName, still, flowing);
    }
    
    @SideOnly(Side.CLIENT)
    public void addTooltipInfo(final FluidStack fluidStack, @Nullable final EntityPlayer player, final List<String> tooltip) {
    }
    
    static {
        OPTIONAL_FLUID_STACK = (DataSerializer)new DataSerializer<Optional<FluidStack>>() {
            public void write(final PacketBuffer buf, final Optional<FluidStack> value) {
                buf.writeBoolean(value.isPresent());
                final FluidStack fs = (FluidStack)value.orNull();
                if (fs != null) {
                    buf.func_150786_a(fs.writeToNBT(new NBTTagCompound()));
                }
            }
            
            public Optional<FluidStack> read(final PacketBuffer buf) throws IOException {
                final FluidStack fs = buf.readBoolean() ? FluidStack.loadFluidStackFromNBT(buf.func_150793_b()) : null;
                return (Optional<FluidStack>)Optional.fromNullable((Object)fs);
            }
            
            public DataParameter<Optional<FluidStack>> func_187161_a(final int id) {
                return (DataParameter<Optional<FluidStack>>)new DataParameter(id, (DataSerializer)this);
            }
            
            public Optional<FluidStack> copyValue(final Optional<FluidStack> value) {
                return (Optional<FluidStack>)(value.isPresent() ? Optional.of((Object)((FluidStack)value.get()).copy()) : Optional.absent());
            }
        };
    }
    
    public static class FluidPotion extends IEFluid
    {
        public FluidPotion(final String fluidName, final ResourceLocation still, final ResourceLocation flowing) {
            super(fluidName, still, flowing);
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void addTooltipInfo(final FluidStack fluidStack, @Nullable final EntityPlayer player, final List<String> tooltip) {
            if (fluidStack != null && fluidStack.tag != null) {
                final List<PotionEffect> effects = PotionUtils.func_185185_a(fluidStack.tag);
                if (effects.isEmpty()) {
                    tooltip.add(TextFormatting.GRAY + I18n.func_74838_a("effect.none").trim());
                }
                else {
                    for (final PotionEffect potioneffect : effects) {
                        String s1 = I18n.func_74838_a(potioneffect.func_76453_d()).trim();
                        final Potion potion = potioneffect.func_188419_a();
                        if (potioneffect.func_76458_c() > 0) {
                            s1 = s1 + " " + I18n.func_74838_a("potion.potency." + potioneffect.func_76458_c()).trim();
                        }
                        if (potioneffect.func_76459_b() > 20) {
                            s1 = s1 + " (" + Potion.func_188410_a(potioneffect, 1.0f) + ")";
                        }
                        if (potion.func_76398_f()) {
                            tooltip.add(TextFormatting.RED + s1);
                        }
                        else {
                            tooltip.add(TextFormatting.BLUE + s1);
                        }
                    }
                }
                final PotionType potionType = PotionUtils.func_185187_c(fluidStack.tag);
                if (potionType != PotionTypes.field_185229_a) {
                    final String modID = potionType.getRegistryName().func_110624_b();
                    tooltip.add(TextFormatting.DARK_GRAY + I18n.func_74837_a("desc.immersiveengineering.info.potionMod", new Object[] { Utils.getModName(modID) }));
                }
            }
        }
        
        public String getLocalizedName(final FluidStack stack) {
            if (stack == null || stack.tag == null) {
                return super.getLocalizedName(stack);
            }
            return I18n.func_74838_a(PotionUtils.func_185187_c(stack.tag).func_185174_b("potion.effect."));
        }
        
        public int getColor(final FluidStack stack) {
            if (stack == null || stack.tag != null) {
                return 0xFF000000 | PotionUtils.func_185181_a((Collection)PotionUtils.func_185185_a(stack.tag));
            }
            return -16776961;
        }
    }
}
