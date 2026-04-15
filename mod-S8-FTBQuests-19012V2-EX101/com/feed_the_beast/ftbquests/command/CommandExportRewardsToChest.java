// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.command;

import net.minecraft.command.CommandException;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftblib.FTBLib;
import net.minecraft.command.WrongUsageException;
import java.util.Iterator;
import java.util.Collection;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.quest.loot.RewardTable;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;

public class CommandExportRewardsToChest extends CommandFTBQuestsBase
{
    public String func_71517_b() {
        return "export_rewards_to_chest";
    }
    
    public List<String> func_184883_a(final MinecraftServer server, final ICommandSender sender, final String[] args, @Nullable final BlockPos pos) {
        if (args.length == 1) {
            final List<String> list = new ArrayList<String>(ServerQuestFile.INSTANCE.rewardTables.size());
            for (final RewardTable table : ServerQuestFile.INSTANCE.rewardTables) {
                if (table.lootCrate != null) {
                    list.add(table.lootCrate.stringID);
                }
            }
            for (final RewardTable table : ServerQuestFile.INSTANCE.rewardTables) {
                if (table.lootCrate == null) {
                    list.add(QuestObjectBase.getCodeString(table));
                }
            }
            return func_175762_a(args, (Collection)list);
        }
        return super.func_184883_a(server, sender, args, pos);
    }
    
    public void func_184881_a(final MinecraftServer server, final ICommandSender sender, final String[] args) throws CommandException {
        final EntityPlayerMP player = func_71521_c(sender);
        if (args.length < 1) {
            throw new WrongUsageException(this.func_71518_a(sender), new Object[0]);
        }
        final RewardTable table = ServerQuestFile.INSTANCE.getRewardTable(args[0]);
        if (table == null) {
            throw FTBLib.error(sender, "commands.ftbquests.import_rewards_from_chest.invalid_id", new Object[] { args[0] });
        }
        final RayTraceResult ray = MathUtils.rayTrace((EntityPlayer)player, false);
        if (ray != null && ray.field_72313_a == RayTraceResult.Type.BLOCK) {
            final TileEntity tileEntity = player.field_70170_p.func_175625_s(ray.func_178782_a());
            if (tileEntity != null) {
                final IItemHandler handler = (IItemHandler)tileEntity.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, ray.field_178784_b);
                if (handler != null) {
                    int r = 0;
                    for (final WeightedReward reward : table.rewards) {
                        final Object object = reward.reward.getIngredient();
                        if (object instanceof ItemStack && !((ItemStack)object).func_190926_b()) {
                            final ItemStack stack1 = ((ItemStack)object).func_77946_l();
                            stack1.func_190920_e(1);
                            if (!ItemHandlerHelper.insertItem(handler, stack1, false).func_190926_b()) {
                                continue;
                            }
                            ++r;
                        }
                    }
                    sender.func_145747_a((ITextComponent)new TextComponentTranslation("commands.ftbquests.export_rewards_to_chest.text", new Object[] { Integer.toString(r), Integer.toString(table.rewards.size()), table.getTitle() }));
                }
            }
        }
    }
}
