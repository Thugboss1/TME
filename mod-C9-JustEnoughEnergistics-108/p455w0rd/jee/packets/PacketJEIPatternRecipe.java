// 
// Decompiled by Procyon v0.6.0
// 

package p455w0rd.jee.packets;

import net.minecraftforge.items.IItemHandler;
import appeng.api.networking.IGrid;
import appeng.api.networking.IGridNode;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import appeng.util.inv.WrapperInvItemHandler;
import appeng.util.helpers.ItemHandlerUtil;
import appeng.api.networking.security.ISecurityGrid;
import appeng.api.networking.storage.IStorageGrid;
import appeng.api.networking.security.IActionHost;
import appeng.container.implementations.ContainerPatternTerm;
import appeng.helpers.IContainerCraftingPacket;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketJEIPatternRecipe implements IMessage, IMessageHandler<PacketJEIPatternRecipe, IMessage>
{
    NBTTagCompound input;
    NBTTagCompound output;
    
    public PacketJEIPatternRecipe() {
    }
    
    public PacketJEIPatternRecipe(@Nonnull final NBTTagCompound input, @Nullable final NBTTagCompound output) {
        this.input = input;
        this.output = output;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.input = ByteBufUtils.readTag(buf);
        if (buf.readBoolean()) {
            this.output = ByteBufUtils.readTag(buf);
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, this.input);
        if (this.output != null) {
            buf.writeBoolean(true);
            ByteBufUtils.writeTag(buf, this.output);
        }
        else {
            buf.writeBoolean(false);
        }
    }
    
    public IMessage onMessage(final PacketJEIPatternRecipe message, final MessageContext ctx) {
        FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> {
            final EntityPlayerMP player = ctx.getServerHandler().field_147369_b;
            final Container con = player.field_71070_bA;
            final ItemStack[] recipe = new ItemStack[9];
            ItemStack[] recipeOutput = null;
            for (int i = 0; i < recipe.length; ++i) {
                final NBTTagCompound currentStack = (NBTTagCompound)message.input.func_74781_a("#" + i);
                ItemStack field_190927_a = null;
                if (currentStack == null) {
                    field_190927_a = ItemStack.field_190927_a;
                }
                else {
                    new(net.minecraft.item.ItemStack.class)();
                    new ItemStack(currentStack);
                }
                final Object o2;
                final int n;
                o2[n] = field_190927_a;
            }
            if (message.output != null) {
                recipeOutput = new ItemStack[3];
                final NBTTagList outputList = message.output.func_150295_c("Outputs", 10);
                for (int j = 0; j < recipeOutput.length; ++j) {
                    recipeOutput[j] = new ItemStack(outputList.func_150305_b(j));
                }
            }
            if (con instanceof IContainerCraftingPacket && con instanceof ContainerPatternTerm) {
                final IContainerCraftingPacket cct = (IContainerCraftingPacket)con;
                IGridNode node = cct.getNetworkNode();
                final IActionHost obj;
                if (node == null && (obj = cct.getActionSource().machine().get()) != null) {
                    node = obj.getActionableNode();
                }
                if (node != null) {
                    final IGrid grid = node.getGrid();
                    if (grid != null) {
                        final IStorageGrid inv = (IStorageGrid)grid.getCache((Class)IStorageGrid.class);
                        final ISecurityGrid security = (ISecurityGrid)grid.getCache((Class)ISecurityGrid.class);
                        final IItemHandler craftMatrix = cct.getInventoryByName("crafting");
                        if (inv != null && recipe != null && security != null) {
                            for (int k = 0; k < craftMatrix.getSlots(); ++k) {
                                ItemStack currentItem = ItemStack.field_190927_a;
                                if (recipe[k] != null) {
                                    currentItem = recipe[k].func_77946_l();
                                }
                                ItemHandlerUtil.setStackInSlot(craftMatrix, k, currentItem);
                            }
                            if (recipeOutput == null) {
                                con.func_75130_a((IInventory)new WrapperInvItemHandler(craftMatrix));
                            }
                        }
                        if (recipeOutput != null && !((ContainerPatternTerm)con).isCraftingMode()) {
                            final IItemHandler outputInv = cct.getInventoryByName("output");
                            for (int l = 0; l < recipeOutput.length; ++l) {
                                ItemHandlerUtil.setStackInSlot(outputInv, l, recipeOutput[l]);
                            }
                        }
                    }
                }
            }
            return;
        });
        return null;
    }
    
    @Nonnull
    private ItemStack canUseInSlot(final int slot, final ItemStack is, final ItemStack[][] recipe) {
        if (recipe != null && recipe[slot] != null) {
            for (final ItemStack stack : recipe[slot]) {
                if (is.func_77969_a(stack)) {
                    return is;
                }
            }
        }
        return ItemStack.field_190927_a;
    }
}
