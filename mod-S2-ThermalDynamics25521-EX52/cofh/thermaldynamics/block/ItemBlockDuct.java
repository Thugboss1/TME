// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.block;

import cofh.thermaldynamics.duct.energy.GridEnergy;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.EnumRarity;
import cofh.thermaldynamics.duct.Duct;
import cofh.thermaldynamics.duct.DuctItem;
import cofh.core.util.helpers.StringHelper;
import cofh.thermaldynamics.duct.TDDucts;
import net.minecraft.item.ItemStack;
import cofh.core.block.BlockCore;
import cofh.core.block.ItemBlockCore;

public class ItemBlockDuct extends ItemBlockCore
{
    int offset;
    
    public ItemBlockDuct(final BlockCore block) {
        super(block);
        this.offset = ((BlockDuct)block).offset;
    }
    
    public String func_77667_c(final ItemStack item) {
        return TDDucts.isValid(this.id(item)) ? ("tile.thermaldynamics.duct." + TDDucts.getType(this.id(item)).unlocalizedName) : super.func_77667_c(item);
    }
    
    public String func_77653_i(final ItemStack item) {
        if (TDDucts.isValid(this.id(item))) {
            final Duct type = TDDucts.getType(this.id(item));
            String opaqueLocalized = null;
            String modeLocalized = null;
            String unloc = this.func_77657_g(item);
            if (type.opaque) {
                if (StringHelper.canLocalize(unloc + ".opaque.name")) {
                    unloc += ".opaque";
                }
                else {
                    opaqueLocalized = "tile.thermaldynamics.duct.opaque.name";
                }
            }
            if (type instanceof DuctItem && item.func_77978_p() != null) {
                if (item.func_77978_p().func_74771_c("DenseType") == 1) {
                    if (StringHelper.canLocalize(unloc + ".dense.name")) {
                        unloc += ".dense";
                    }
                    else {
                        modeLocalized = "tile.thermaldynamics.duct.dense.name";
                    }
                }
                else if (item.func_77978_p().func_74771_c("DenseType") == 2) {
                    if (StringHelper.canLocalize(unloc + ".vacuum.name")) {
                        unloc += ".vacuum";
                    }
                    else {
                        modeLocalized = "tile.thermaldynamics.duct.vacuum.name";
                    }
                }
            }
            String ret = StringHelper.localize(unloc + ".name");
            if (opaqueLocalized != null) {
                ret = StringHelper.localizeFormat(opaqueLocalized, new Object[] { ret });
            }
            if (modeLocalized != null) {
                ret = StringHelper.localizeFormat(modeLocalized, new Object[] { ret });
            }
            return ret;
        }
        return super.func_77653_i(item);
    }
    
    public int id(final ItemStack item) {
        return this.offset + item.func_77952_i();
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        final int ductId = this.id(stack);
        if (TDDucts.isValid(ductId)) {
            return TDDucts.getType(ductId).rarity;
        }
        return EnumRarity.UNCOMMON;
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            if (ItemHelper.itemsIdentical(stack, TDDucts.structure.itemStack)) {
                tooltip.add(StringHelper.getInfoText("info.thermaldynamics.duct.cover"));
            }
            return;
        }
        final int ductId = this.id(stack);
        if (!TDDucts.isValid(ductId)) {
            return;
        }
        final Duct duct = TDDucts.getType(ductId);
        switch (duct.ductType) {
            case ENERGY: {
                tooltip.add(StringHelper.localize("info.thermaldynamics.duct.energy"));
                if (duct != TDDucts.energySuperCond) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.transfer") + ": " + "§e" + GridEnergy.XFER[duct.type] + "§7" + " RF/t.");
                }
                else {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.transfer") + ": " + "§b" + StringHelper.localize("info.cofh.infinite") + "§7" + " RF/t.");
                    tooltip.add(StringHelper.getInfoText("tile.thermaldynamics.duct.energySuper.info"));
                }
                tooltip.add(StringHelper.getNoticeText("info.thermaldynamics.transferConnection"));
                break;
            }
            case FLUID: {
                if (duct.type == 0) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.fluid"));
                    tooltip.add(StringHelper.getInfoText("tile.thermaldynamics.duct.fluidBasic.info"));
                }
                else if (duct.type == 1) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.fluid"));
                    tooltip.add(StringHelper.getInfoText("tile.thermaldynamics.duct.fluidHardened.info"));
                }
                else if (duct.type == 2) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.fluidEnergy"));
                    tooltip.add(StringHelper.localize("info.thermaldynamics.transfer") + ": " + "§e" + GridEnergy.XFER[1] + "§7" + " RF/t.");
                    tooltip.add(StringHelper.getInfoText("tile.thermaldynamics.duct.fluidHardened.info"));
                }
                else if (duct.type == 3) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.fluid"));
                    tooltip.add(StringHelper.getInfoText("tile.thermaldynamics.duct.fluidSuper.info"));
                }
                if (duct.type != 3) {
                    tooltip.add(StringHelper.getNoticeText("info.thermaldynamics.transferFluid"));
                    break;
                }
                break;
            }
            case ITEM: {
                if (duct.type == 0) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.item"));
                }
                else if (duct.type == 1) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.item"));
                    tooltip.add(StringHelper.getInfoText("tile.thermaldynamics.duct.itemFast.info"));
                }
                else if (duct.type == 2) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.itemEnergy"));
                    tooltip.add(StringHelper.localize("info.thermaldynamics.transfer") + ": " + "§e" + GridEnergy.XFER[1] + "§7" + " RF/t.");
                }
                else if (duct.type == 3) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.itemEnergy"));
                    tooltip.add(StringHelper.localize("info.thermaldynamics.transfer") + ": " + "§e" + GridEnergy.XFER[1] + "§7" + " RF/t.");
                    tooltip.add(StringHelper.getInfoText("tile.thermaldynamics.duct.itemFast.info"));
                }
                if (stack.func_77942_o()) {
                    final byte pathWeight = stack.func_77978_p().func_74771_c("DenseType");
                    if (pathWeight == 1) {
                        tooltip.add(StringHelper.getInfoText("info.thermaldynamics.duct.dense"));
                    }
                    else if (pathWeight == 2) {
                        tooltip.add(StringHelper.getInfoText("info.thermaldynamics.duct.vacuum"));
                    }
                    break;
                }
                break;
            }
            case STRUCTURAL: {
                if (duct == TDDucts.structure) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.structure"));
                    tooltip.add(StringHelper.getInfoText("info.thermaldynamics.duct.cover"));
                    break;
                }
                if (duct == TDDucts.lightDuct) {
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.structure"));
                    tooltip.add(StringHelper.localize("info.thermaldynamics.duct.light"));
                    break;
                }
                break;
            }
            case TRANSPORT: {
                tooltip.add(StringHelper.localize("info.thermaldynamics.duct.transport"));
                if (duct == TDDucts.transportLongRange) {
                    tooltip.add(StringHelper.getInfoText("info.thermaldynamics.duct.transportLongRange"));
                    break;
                }
                if (duct == TDDucts.transportLinking) {
                    tooltip.add(StringHelper.getInfoText("info.thermaldynamics.duct.transportCrossover"));
                    break;
                }
                break;
            }
            case CRAFTING: {
                tooltip.add(StringHelper.localize("info.thermaldynamics.duct.crafting"));
                break;
            }
        }
    }
}
