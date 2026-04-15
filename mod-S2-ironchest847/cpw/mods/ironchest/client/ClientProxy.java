// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.client;

import net.minecraft.client.Minecraft;
import net.minecraft.tileentity.TileEntity;
import cpw.mods.ironchest.client.gui.shulker.GUIShulkerChest;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import net.minecraft.inventory.IInventory;
import cpw.mods.ironchest.client.gui.chest.GUIChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import cpw.mods.ironchest.client.renderer.shulker.TileEntityIronShulkerBoxRenderer;
import cpw.mods.ironchest.common.blocks.shulker.IronShulkerBoxType;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import cpw.mods.ironchest.client.renderer.chest.TileEntityIronChestRenderer;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cpw.mods.ironchest.common.CommonProxy;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy
{
    @Override
    public void preInit() {
        for (final IronChestType type : IronChestType.values()) {
            if (type.clazz != null) {
                ClientRegistry.bindTileEntitySpecialRenderer((Class)type.clazz, (TileEntitySpecialRenderer)new TileEntityIronChestRenderer());
            }
        }
        for (final IronShulkerBoxType type2 : IronShulkerBoxType.values()) {
            if (type2.clazz != null) {
                ClientRegistry.bindTileEntitySpecialRenderer((Class)type2.clazz, (TileEntitySpecialRenderer)new TileEntityIronShulkerBoxRenderer());
            }
        }
    }
    
    @Override
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        final TileEntity te = world.func_175625_s(new BlockPos(x, y, z));
        if (te != null && te instanceof TileEntityIronChest) {
            return GUIChest.GUI.buildGUI(IronChestType.values()[ID], (IInventory)player.field_71071_by, (TileEntityIronChest)te);
        }
        if (te != null && te instanceof TileEntityIronShulkerBox) {
            return GUIShulkerChest.GUI.buildGUI(IronShulkerBoxType.values()[ID], (IInventory)player.field_71071_by, (TileEntityIronShulkerBox)te);
        }
        return null;
    }
    
    @Override
    public World getClientWorld() {
        return (World)Minecraft.func_71410_x().field_71441_e;
    }
}
