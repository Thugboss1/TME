// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.tiles;

import forestry.mail.gui.ContainerMailbox;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.mail.gui.GuiMailbox;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import buildcraft.api.statements.ITriggerExternal;
import java.util.Collection;
import forestry.api.mail.ILetter;
import forestry.mail.EnumDeliveryState;
import forestry.api.mail.IMailAddress;
import forestry.mail.PostRegistry;
import net.minecraft.inventory.IInventory;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.World;
import forestry.api.mail.IPostalState;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import forestry.api.mail.PostManager;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.inventory.IInventoryAdapter;
import forestry.core.inventory.InventoryAdapter;
import forestry.core.tiles.TileBase;

public class TileMailbox extends TileBase
{
    public TileMailbox() {
        this.setInternalInventory(new InventoryAdapter(84, "Letters").disableAutomation());
    }
    
    @Override
    public void openGui(final EntityPlayer player, final ItemStack heldItem) {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (PostManager.postRegistry.isLetter(heldItem)) {
            final IPostalState result = this.tryDispatchLetter(heldItem);
            if (!result.isOk()) {
                player.func_145747_a((ITextComponent)new TextComponentString(result.getDescription()));
            }
            else {
                heldItem.func_190918_g(1);
            }
        }
        else {
            super.openGui(player, heldItem);
        }
    }
    
    public IInventory getOrCreateMailInventory(final World world, final GameProfile playerProfile) {
        if (world.field_72995_K) {
            return (IInventory)this.getInternalInventory();
        }
        final IMailAddress address = PostManager.postRegistry.getMailAddress(playerProfile);
        return (IInventory)PostRegistry.getOrCreatePOBox(world, address);
    }
    
    private IPostalState tryDispatchLetter(final ItemStack letterStack) {
        final ILetter letter = PostManager.postRegistry.getLetter(letterStack);
        IPostalState result;
        if (letter != null) {
            result = PostManager.postRegistry.getPostOffice(this.field_145850_b).lodgeLetter(this.field_145850_b, letterStack, true);
        }
        else {
            result = EnumDeliveryState.NOT_MAILABLE;
        }
        return result;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    @Override
    public void addExternalTriggers(final Collection<ITriggerExternal> triggers, @Nonnull final EnumFacing side, final TileEntity tile) {
        super.addExternalTriggers(triggers, side, tile);
    }
    
    @SideOnly(Side.CLIENT)
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiMailbox(player.field_71071_by, this);
    }
    
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerMailbox(player.field_71071_by, this);
    }
}
