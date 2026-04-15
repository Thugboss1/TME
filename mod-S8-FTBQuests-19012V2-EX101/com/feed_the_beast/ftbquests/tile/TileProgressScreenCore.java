// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.tile;

import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.lib.config.ConfigBlockState;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import java.util.function.Predicate;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import com.feed_the_beast.ftbquests.util.ConfigQuestObject;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.lib.config.ConfigNull;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.block.BlockProgressScreen;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockHorizontal;
import com.feed_the_beast.ftbquests.block.FTBQuestsBlocks;
import com.latmod.mods.itemfilters.api.PaintAPI;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import com.feed_the_beast.ftblib.lib.tile.EnumSaveType;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.util.BlockUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;

public class TileProgressScreenCore extends TileWithTeam implements IConfigCallback, IProgressScreen
{
    public EnumFacing facing;
    public int chapter;
    public int width;
    public int height;
    public IBlockState skin;
    public boolean fullscreen;
    public boolean hideIcons;
    
    public TileProgressScreenCore() {
        this.chapter = 0;
        this.width = 0;
        this.height = 0;
        this.skin = BlockUtils.AIR_STATE;
        this.fullscreen = false;
        this.hideIcons = false;
    }
    
    @Override
    protected void writeData(final NBTTagCompound nbt, final EnumSaveType type) {
        super.writeData(nbt, type);
        if (!type.item) {
            nbt.func_74778_a("Facing", this.getFacing().func_176610_l());
        }
        if (this.chapter != 0) {
            nbt.func_74768_a("Chapter", this.chapter);
        }
        if (this.width > 0) {
            nbt.func_74774_a("Width", (byte)this.width);
        }
        if (this.height > 0) {
            nbt.func_74774_a("Height", (byte)this.height);
        }
        if (this.skin != BlockUtils.AIR_STATE) {
            nbt.func_74778_a("Skin", BlockUtils.getNameFromState(this.skin));
        }
        if (this.fullscreen) {
            nbt.func_74757_a("Fullscreen", true);
        }
        if (this.hideIcons) {
            nbt.func_74757_a("HideIcons", true);
        }
    }
    
    @Override
    protected void readData(final NBTTagCompound nbt, final EnumSaveType type) {
        super.readData(nbt, type);
        if (!type.item) {
            this.facing = EnumFacing.func_176739_a(nbt.func_74779_i("Facing"));
        }
        this.chapter = nbt.func_74762_e("Chapter");
        this.width = nbt.func_74771_c("Width");
        this.height = nbt.func_74771_c("Height");
        this.skin = BlockUtils.getStateFromName(nbt.func_74779_i("Skin"));
        this.fullscreen = nbt.func_74767_n("Fullscreen");
        this.hideIcons = nbt.func_74767_n("HideIcons");
        this.func_145836_u();
    }
    
    public final void resetData() {
        this.team = "";
        this.indestructible = false;
        this.facing = null;
        this.chapter = 0;
        this.width = 0;
        this.height = 0;
        this.skin = BlockUtils.AIR_STATE;
        this.fullscreen = false;
        this.hideIcons = false;
        this.func_145836_u();
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == PaintAPI.CAPABILITY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == PaintAPI.CAPABILITY) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public EnumFacing getFacing() {
        if (this.facing == null) {
            final IBlockState state = this.getBlockState();
            if (state.func_177230_c() == FTBQuestsBlocks.PROGRESS_SCREEN) {
                this.facing = (EnumFacing)this.getBlockState().func_177229_b((IProperty)BlockHorizontal.field_185512_D);
            }
            else {
                this.facing = EnumFacing.NORTH;
            }
        }
        return this.facing;
    }
    
    public TileProgressScreenCore getScreen() {
        return this;
    }
    
    public void func_145836_u() {
        super.func_145836_u();
        this.facing = null;
    }
    
    protected boolean notifyBlock() {
        return !this.field_145850_b.field_72995_K;
    }
    
    public AxisAlignedBB getRenderBoundingBox() {
        return BlockProgressScreen.getScreenAABB(this.field_174879_c, this.getFacing(), this.width, this.height);
    }
    
    public double func_145833_n() {
        final double d = 32.0 * (2 + this.height);
        return d * d;
    }
    
    public void onClicked(final EntityPlayerMP player, final double x, final double y) {
        final boolean editor = FTBQuests.canEdit((EntityPlayer)player);
        if (player.func_70093_af()) {
            if (editor || this.isOwner((EntityPlayer)player)) {
                final boolean editorOrDestructible = editor || !this.indestructible;
                final ConfigGroup group0 = ConfigGroup.newGroup("tile");
                group0.setDisplayName((ITextComponent)new TextComponentTranslation("tile.ftbquests.progress_screen.name", new Object[0]));
                final ConfigGroup config = group0.getGroup("ftbquests.screen");
                if (editor) {
                    config.add("team", (ConfigValue)this.createTeamConfig(), (ConfigValue)ConfigNull.INSTANCE).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.team", new Object[0]));
                }
                config.add("chapter", (ConfigValue)new ConfigQuestObject(ServerQuestFile.INSTANCE, this.chapter, QuestObjectType.CHAPTER) {
                    @Override
                    public void setObject(final int v) {
                        TileProgressScreenCore.this.chapter = v;
                    }
                }, (ConfigValue)ConfigNull.INSTANCE).setCanEdit(editorOrDestructible).setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.chapter", new Object[0]));
                config.add("skin", (ConfigValue)new ConfigBlockState(this.skin) {
                    public void setBlockState(final IBlockState v) {
                        TileProgressScreenCore.this.skin = v;
                    }
                }, (ConfigValue)new ConfigBlockState(BlockUtils.AIR_STATE)).setCanEdit(editorOrDestructible);
                config.addBool("fullscreen", () -> this.fullscreen, v -> this.fullscreen = v, false).setCanEdit(editorOrDestructible);
                config.addBool("hide_icons", () -> this.hideIcons, v -> this.hideIcons = v, false).setCanEdit(editorOrDestructible);
                if (editor) {
                    config.addBool("indestructible", () -> this.indestructible, v -> this.indestructible = v, false);
                }
                FTBLibAPI.editServerConfig(player, group0, (IConfigCallback)this);
            }
        }
        else if (!this.indestructible) {
            final Chapter c = ServerQuestFile.INSTANCE.getChapter(this.chapter);
            final QuestData data = ServerQuestFile.INSTANCE.getData(this.team);
            if (c != null && data != null) {
                final List<Chapter> chapters = c.file.getVisibleChapters(data, true);
                this.chapter = chapters.get((chapters.indexOf(c) + 1) % chapters.size()).id;
                this.func_145836_u();
                this.func_70296_d();
                BlockUtils.notifyBlockUpdate(this.field_145850_b, this.field_174879_c, this.getBlockState());
            }
        }
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.func_145836_u();
        this.func_70296_d();
        BlockUtils.notifyBlockUpdate(this.field_145850_b, this.field_174879_c, this.getBlockState());
    }
    
    public void onLoad() {
        if (this.func_145838_q() != FTBQuestsBlocks.PROGRESS_SCREEN) {
            final boolean xaxis = this.getFacing().func_176740_k() == EnumFacing.Axis.X;
            for (int y = 0; y < this.height + 1; ++y) {
                for (int x = -this.width; x <= this.width; ++x) {
                    final int offX = xaxis ? 0 : x;
                    final int offZ = xaxis ? x : 0;
                    this.field_145850_b.func_175698_g(new BlockPos(this.field_174879_c.func_177958_n() + offX, this.field_174879_c.func_177956_o() + y, this.field_174879_c.func_177952_p() + offZ));
                }
            }
        }
        this.func_70296_d();
    }
    
    public void func_70296_d() {
        this.sendDirtyUpdate();
    }
}
