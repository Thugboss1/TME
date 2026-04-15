// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.handler.event;

import net.minecraft.tileentity.TileEntityFurnace;
import WayofTime.bloodmagic.item.types.ComponentTypes;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import java.util.List;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import net.minecraft.item.EnumDyeColor;
import java.util.ArrayList;
import WayofTime.bloodmagic.iface.IUpgradeTrainer;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.item.ItemBanner;
import net.minecraft.init.Items;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.FluidStack;
import WayofTime.bloodmagic.block.BlockLifeEssence;
import net.minecraftforge.common.ForgeModContainer;
import WayofTime.bloodmagic.util.helper.NBTHelper;
import WayofTime.bloodmagic.item.ItemInscriptionTool;
import WayofTime.bloodmagic.event.AltarCraftedEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic")
public class CraftingHandler
{
    @SubscribeEvent
    public static void onAltarCrafted(final AltarCraftedEvent event) {
        if (event.getOutput() == null) {
            return;
        }
        if (event.getOutput().func_77973_b() instanceof ItemInscriptionTool) {
            NBTHelper.checkNBT(event.getOutput());
            event.getOutput().func_77978_p().func_74768_a("uses", 10);
        }
        if (event.getOutput().func_77973_b() == ForgeModContainer.getInstance().universalBucket && event.getAltarRecipe().getSyphon() == 1000) {
            final NBTTagCompound bucketTags = FluidUtil.getFilledBucket(new FluidStack(BlockLifeEssence.getLifeEssence(), 1000)).func_77978_p();
            event.getOutput().func_77982_d(bucketTags);
        }
    }
    
    @SubscribeEvent
    public static void onAnvil(final AnvilUpdateEvent event) {
        if (event.getLeft().func_77973_b() == RegistrarBloodMagicItems.SIGIL_HOLDING) {
            if (event.getRight().func_77973_b() == Items.field_151057_cb) {
                final ItemStack output = event.getLeft().func_77946_l();
                if (!output.func_77942_o()) {
                    output.func_77982_d(new NBTTagCompound());
                }
                output.func_77978_p().func_74778_a("color", event.getRight().func_82833_r());
                event.setCost(1);
                event.setOutput(output);
                return;
            }
            if (event.getRight().func_77973_b() == Items.field_151100_aR) {
                final EnumDyeColor dyeColor = ItemBanner.func_179225_h(event.getRight());
                final ItemStack output2 = event.getLeft().func_77946_l();
                if (!output2.func_77942_o()) {
                    output2.func_77982_d(new NBTTagCompound());
                }
                output2.func_77978_p().func_74778_a("color", String.valueOf(Utils.DYE_COLOR_VALUES.getOrDefault(dyeColor, 0)));
                event.setCost(1);
                event.setOutput(output2);
                return;
            }
        }
        if (event.getLeft().func_77973_b() == Items.field_151122_aG && event.getRight().func_77973_b() == Items.field_185160_cR && !event.getRight().func_77951_h()) {
            ItemStack output = new ItemStack(RegistrarBloodMagicItems.UPGRADE_TOME);
            output = NBTHelper.checkNBT(output);
            ItemHelper.LivingUpgrades.setKey(output, "bloodmagic.upgrade.elytra");
            ItemHelper.LivingUpgrades.setLevel(output, 1);
            event.setCost(30);
            event.setOutput(output);
            return;
        }
        if (event.getLeft().func_77973_b() == RegistrarBloodMagicItems.UPGRADE_TOME && event.getRight().func_77973_b() == RegistrarBloodMagicItems.UPGRADE_TOME) {
            final LivingArmourUpgrade leftUpgrade = ItemHelper.LivingUpgrades.getUpgrade(event.getLeft());
            if (leftUpgrade != null && !leftUpgrade.isDowngrade() && ItemHelper.LivingUpgrades.getKey(event.getLeft()).equals(ItemHelper.LivingUpgrades.getKey(event.getRight()))) {
                final int leftLevel = ItemHelper.LivingUpgrades.getLevel(event.getLeft());
                final int rightLevel = ItemHelper.LivingUpgrades.getLevel(event.getRight());
                if (leftLevel == rightLevel && leftLevel < leftUpgrade.getMaxTier() - 1) {
                    final ItemStack outputStack = event.getLeft().func_77946_l();
                    ItemHelper.LivingUpgrades.setLevel(outputStack, leftLevel + 1);
                    event.setCost(leftLevel + 2);
                    event.setOutput(outputStack);
                    return;
                }
            }
        }
        if (event.getLeft().func_77973_b() instanceof IUpgradeTrainer && event.getRight().func_77973_b() == RegistrarBloodMagicItems.UPGRADE_TOME) {
            final LivingArmourUpgrade rightUpgrade = ItemHelper.LivingUpgrades.getUpgrade(event.getRight());
            if (rightUpgrade != null) {
                final String key = ItemHelper.LivingUpgrades.getKey(event.getRight());
                final ItemStack outputStack2 = event.getLeft().func_77946_l();
                final List<String> keyList = new ArrayList<String>();
                keyList.add(key);
                if (((IUpgradeTrainer)event.getLeft().func_77973_b()).setTrainedUpgrades(outputStack2, keyList)) {
                    event.setCost(1);
                    event.setOutput(outputStack2);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void handleFuelLevel(final FurnaceFuelBurnTimeEvent event) {
        if (ItemStack.func_179545_c(event.getItemStack(), ComponentTypes.SAND_COAL.getStack())) {
            event.setBurnTime(TileEntityFurnace.func_145952_a(new ItemStack(Items.field_151044_h)));
        }
    }
}
