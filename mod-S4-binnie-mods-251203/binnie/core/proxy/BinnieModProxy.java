// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.proxy;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import binnie.core.network.packet.MessageBase;
import binnie.core.BinnieCore;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.gui.IBinnieGUID;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.item.Item;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import binnie.core.AbstractMod;

public class BinnieModProxy implements IBinnieModProxy
{
    @Nullable
    private AbstractMod mod;
    
    private AbstractMod getMod() {
        Preconditions.checkState(this.mod != null, (Object)"Mod has not been set");
        return this.mod;
    }
    
    @Override
    public void setMod(final AbstractMod mod) {
        this.mod = mod;
    }
    
    @Override
    public Item registerItem(final Item item) {
        ForgeRegistries.ITEMS.register((IForgeRegistryEntry)item);
        return item;
    }
    
    @Override
    public Block registerBlock(final Block block) {
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)block);
        return block;
    }
    
    @Override
    public <T extends Block> void registerBlock(final T block, final ItemBlock itemBlock) {
        this.registerBlock(block);
        if (itemBlock.getRegistryName() == null) {
            itemBlock.setRegistryName(block.getRegistryName());
        }
        this.registerItem((Item)itemBlock);
    }
    
    @Override
    public void registerModels() {
    }
    
    @Override
    public void registerItemAndBlockColors() {
    }
    
    @Override
    public void openGui(final IBinnieGUID ID, final EntityPlayer player, final BlockPos pos) {
        BinnieCore.getBinnieProxy().openGui(this.getMod(), ID.ordinal(), player, pos);
    }
    
    @Override
    public void sendToAll(final MessageBase packet) {
        this.getMod().getNetworkWrapper().sendToAll((IMessage)packet.GetMessage());
    }
    
    @Override
    public void sendToPlayer(final MessageBase packet, final EntityPlayer entityplayer) {
        if (entityplayer instanceof EntityPlayerMP) {
            this.getMod().getNetworkWrapper().sendTo((IMessage)packet.GetMessage(), (EntityPlayerMP)entityplayer);
        }
    }
    
    @Override
    public void sendToServer(final MessageBase packet) {
        this.getMod().getNetworkWrapper().sendToServer((IMessage)packet.GetMessage());
    }
    
    public void registerModel(final Item item, final int meta, final ModelResourceLocation modelResourceLocation) {
    }
    
    @Override
    public void preInit() {
    }
    
    @Override
    public void init() {
    }
    
    @Override
    public void postInit() {
    }
}
