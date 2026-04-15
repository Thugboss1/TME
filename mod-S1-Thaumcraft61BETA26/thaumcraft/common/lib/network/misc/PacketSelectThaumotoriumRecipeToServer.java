// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.network.misc;

import net.minecraft.util.IThreadListener;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import thaumcraft.api.crafting.CrucibleRecipe;
import thaumcraft.common.tiles.crafting.TileThaumatorium;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketSelectThaumotoriumRecipeToServer implements IMessage, IMessageHandler<PacketSelectThaumotoriumRecipeToServer, IMessage>
{
    private long pos;
    private int hash;
    
    public PacketSelectThaumotoriumRecipeToServer() {
    }
    
    public PacketSelectThaumotoriumRecipeToServer(final EntityPlayer player, final BlockPos pos, final int recipeHash) {
        this.pos = pos.func_177986_g();
        this.hash = recipeHash;
    }
    
    public void toBytes(final ByteBuf buffer) {
        buffer.writeLong(this.pos);
        buffer.writeInt(this.hash);
    }
    
    public void fromBytes(final ByteBuf buffer) {
        this.pos = buffer.readLong();
        this.hash = buffer.readInt();
    }
    
    public IMessage onMessage(final PacketSelectThaumotoriumRecipeToServer message, final MessageContext ctx) {
        final IThreadListener mainThread = (IThreadListener)ctx.getServerHandler().field_147369_b.func_71121_q();
        mainThread.func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                final World world = (World)ctx.getServerHandler().field_147369_b.func_71121_q();
                final Entity player = (Entity)ctx.getServerHandler().field_147369_b;
                final BlockPos bp = BlockPos.func_177969_a(message.pos);
                if (world != null && player != null && player instanceof EntityPlayer && bp != null) {
                    final TileEntity te = world.func_175625_s(bp);
                    if (te != null && te instanceof TileThaumatorium) {
                        final TileThaumatorium thaumatorium = (TileThaumatorium)te;
                        int i = 0;
                        boolean flag = false;
                        for (final int hash : thaumatorium.recipeHash) {
                            if (message.hash == hash) {
                                thaumatorium.recipeEssentia.remove(i);
                                thaumatorium.recipePlayer.remove(i);
                                thaumatorium.recipeHash.remove(i);
                                thaumatorium.currentCraft = -1;
                                flag = true;
                                break;
                            }
                            ++i;
                        }
                        if (!flag && thaumatorium.recipeHash.size() < thaumatorium.maxRecipes) {
                            for (final CrucibleRecipe cr : thaumatorium.recipes) {
                                if (cr.hash == message.hash) {
                                    thaumatorium.recipeEssentia.add(cr.getAspects().copy());
                                    thaumatorium.recipePlayer.add(player.func_70005_c_());
                                    thaumatorium.recipeHash.add(cr.hash);
                                    flag = true;
                                    break;
                                }
                            }
                        }
                        if (flag) {
                            thaumatorium.func_70296_d();
                            thaumatorium.syncTile(false);
                        }
                    }
                }
            }
        });
        return null;
    }
}
