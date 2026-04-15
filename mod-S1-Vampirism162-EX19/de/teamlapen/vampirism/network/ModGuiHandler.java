// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.network;

import de.teamlapen.vampirism.inventory.AlchemicalCauldronContainer;
import de.teamlapen.vampirism.inventory.HunterBasicContainer;
import de.teamlapen.vampirism.inventory.BloodPotionTableContainer;
import de.teamlapen.vampirism.inventory.HunterWeaponTableContainer;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.client.gui.GuiBloodGrinder;
import de.teamlapen.vampirism.tileentity.TileGrinder;
import de.teamlapen.vampirism.client.gui.GuiNameSword;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import de.teamlapen.vampirism.client.gui.GuiAlchemicalCauldron;
import de.teamlapen.vampirism.tileentity.TileAlchemicalCauldron;
import net.minecraft.client.gui.GuiScreenBook;
import de.teamlapen.vampirism.items.ItemVampireBook;
import net.minecraft.util.EnumHand;
import de.teamlapen.vampirism.client.gui.GuiHunterBasic;
import de.teamlapen.vampirism.client.gui.GuiBloodPotionTable;
import de.teamlapen.vampirism.client.gui.GuiHunterWeaponTable;
import de.teamlapen.vampirism.client.gui.GuiRevertBack;
import de.teamlapen.vampirism.client.gui.GuiHunterTrainer;
import de.teamlapen.vampirism.inventory.HunterTrainerContainer;
import de.teamlapen.vampirism.client.gui.GuiHunterTable;
import de.teamlapen.vampirism.blocks.BlockHunterTable;
import de.teamlapen.vampirism.client.gui.GuiAltarInfusion;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.tileentity.TileAltarInfusion;
import de.teamlapen.vampirism.client.gui.GuiSkills;
import de.teamlapen.vampirism.client.gui.GuiSelectAction;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class ModGuiHandler implements IGuiHandler
{
    public static final int ID_ACTION = 0;
    public static final int ID_SKILL = 1;
    public static final int ID_ALTAR_INFUSION = 2;
    public static final int ID_HUNTER_TABLE = 3;
    public static final int ID_HUNTER_TRAINER = 4;
    public static final int ID_REVERT_BACK = 5;
    public static final int ID_WEAPON_TABLE = 6;
    public static final int ID_BLOOD_POTION_TABLE = 7;
    public static final int ID_HUNTER_BASIC = 8;
    public static final int ID_VAMPIRE_BOOK = 9;
    public static final int ID_ALCHEMICAL_CAULDRON = 10;
    public static final int ID_NAME_SWORD = 11;
    public static final int ID_BLOOD_GRINDER = 12;
    
    public Object getClientGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (id) {
            case 0: {
                return new GuiSelectAction();
            }
            case 1: {
                return new GuiSkills();
            }
            case 2: {
                final TileAltarInfusion tile = (TileAltarInfusion)world.func_175625_s(new BlockPos(x, y, z));
                return new GuiAltarInfusion(player.field_71071_by, tile);
            }
            case 3: {
                return new GuiHunterTable(BlockHunterTable.createInventoryContainer(player, new BlockPos(x, y, z)));
            }
            case 4: {
                return new GuiHunterTrainer(new HunterTrainerContainer(player));
            }
            case 5: {
                return new GuiRevertBack();
            }
            case 6: {
                return new GuiHunterWeaponTable(player.field_71071_by, world, new BlockPos(x, y, z));
            }
            case 7: {
                return new GuiBloodPotionTable(player.field_71071_by, new BlockPos(x, y, z), world);
            }
            case 8: {
                return new GuiHunterBasic(player);
            }
            case 9: {
                final ItemStack itemStack = player.func_184586_b(EnumHand.MAIN_HAND);
                if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ItemVampireBook) {
                    return new GuiScreenBook(player, itemStack, false);
                }
                return null;
            }
            case 10: {
                final TileAlchemicalCauldron alchemicalCauldron = (TileAlchemicalCauldron)world.func_175625_s(new BlockPos(x, y, z));
                return new GuiAlchemicalCauldron(player.field_71071_by, alchemicalCauldron);
            }
            case 11: {
                return new GuiNameSword(player.func_184614_ca());
            }
            case 12: {
                final TileGrinder tileGrinder = (TileGrinder)world.func_175625_s(new BlockPos(x, y, z));
                if (tileGrinder != null) {
                    return new GuiBloodGrinder(tileGrinder.getNewInventoryContainer(player.field_71071_by));
                }
                break;
            }
        }
        return null;
    }
    
    public Object getServerGuiElement(final int id, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (id == 2) {
            final TileAltarInfusion tile = (TileAltarInfusion)world.func_175625_s(new BlockPos(x, y, z));
            if (tile != null) {
                return tile.getNewInventoryContainer(player.field_71071_by);
            }
        }
        if (id == 3) {
            return BlockHunterTable.createInventoryContainer(player, new BlockPos(x, y, z));
        }
        if (id == 4) {
            return new HunterTrainerContainer(player);
        }
        if (id == 6) {
            return new HunterWeaponTableContainer(player.field_71071_by, world, new BlockPos(x, y, z));
        }
        if (id == 7) {
            return new BloodPotionTableContainer(player.field_71071_by, new BlockPos(x, y, z), world);
        }
        if (id == 8) {
            return new HunterBasicContainer(player.field_71071_by);
        }
        if (id == 10) {
            final TileAlchemicalCauldron alchemicalCauldron = (TileAlchemicalCauldron)world.func_175625_s(new BlockPos(x, y, z));
            return new AlchemicalCauldronContainer(player.field_71071_by, alchemicalCauldron);
        }
        if (id == 12) {
            final TileGrinder tileGrinder = (TileGrinder)world.func_175625_s(new BlockPos(x, y, z));
            if (tileGrinder != null) {
                return tileGrinder.getNewInventoryContainer(player.field_71071_by);
            }
        }
        return null;
    }
}
