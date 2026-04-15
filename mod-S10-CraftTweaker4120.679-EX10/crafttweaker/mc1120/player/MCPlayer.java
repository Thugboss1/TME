// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.player;

import net.minecraft.entity.Entity;
import crafttweaker.mc1120.entity.MCEntityItem;
import crafttweaker.api.entity.IEntityItem;
import net.minecraft.server.MinecraftServer;
import net.minecraft.command.ICommandSender;
import crafttweaker.api.player.IFoodStats;
import crafttweaker.api.util.Position3f;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.ItemHandlerHelper;
import crafttweaker.mc1120.network.MessageCopyClipboard;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import crafttweaker.mc1120.network.MessageOpenBrowser;
import crafttweaker.mc1120.CraftTweaker;
import net.minecraft.entity.player.EntityPlayerMP;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.formatting.IFormattedText;
import net.minecraft.util.text.TextComponentString;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.util.text.ITextComponent;
import crafttweaker.api.chat.IChatMessage;
import net.minecraft.nbt.NBTBase;
import crafttweaker.mc1120.data.NBTConverter;
import crafttweaker.api.data.IData;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import crafttweaker.api.player.IPlayer;
import crafttweaker.mc1120.entity.MCEntityLivingBase;

public class MCPlayer extends MCEntityLivingBase implements IPlayer
{
    private final EntityPlayer player;
    
    public MCPlayer(final EntityPlayer player) {
        super((EntityLivingBase)player);
        this.player = player;
    }
    
    @Override
    public EntityPlayer getInternal() {
        return this.player;
    }
    
    @Override
    public String getName() {
        return this.player.func_70005_c_();
    }
    
    @Override
    public IData getData() {
        return NBTConverter.from((NBTBase)this.player.getEntityData(), true);
    }
    
    @Override
    public int getXP() {
        return this.player.field_71068_ca;
    }
    
    @Override
    public void setXP(final int xp) {
        this.player.func_82242_a(-this.player.field_71068_ca);
        this.player.func_82242_a(xp);
    }
    
    @Override
    public void removeXP(final int xp) {
        this.player.func_71023_q(-xp);
    }
    
    @Override
    public void update(final IData data) {
        NBTConverter.updateMap(this.player.getEntityData(), data);
    }
    
    @Override
    public void sendChat(final IChatMessage message) {
        final Object internal = message.getInternal();
        if (!(internal instanceof ITextComponent)) {
            CraftTweakerAPI.logError("not a valid chat message");
            return;
        }
        final ITextComponent text = (ITextComponent)internal;
        if (text.func_150260_c().length() > 30000) {
            final int msgCount = (int)Math.ceil(text.func_150260_c().length() / 30000.0);
            CraftTweakerAPI.logWarning("Message too long, splitting into " + msgCount + " messages");
            for (int i = 0; i < msgCount; ++i) {
                this.player.func_145747_a((ITextComponent)new TextComponentString(text.func_150260_c().substring(30000 * i, Math.min(30000 * (i + 1), text.func_150260_c().length()))));
            }
        }
        else {
            this.player.func_145747_a(text);
        }
    }
    
    @Override
    public void sendChat(final String message) {
        final String[] words = message.split(" ");
        StringBuilder out = new StringBuilder();
        for (int i = 0, wordsLength = words.length; i < wordsLength; ++i) {
            final String word = words[i];
            out.append(word);
            if (i < wordsLength - 1) {
                out.append(' ');
            }
            if (out.length() > 25000) {
                this.player.func_145747_a((ITextComponent)new TextComponentString(out.toString()));
                out = new StringBuilder();
            }
        }
        if (out.length() > 0) {
            this.player.func_145747_a((ITextComponent)new TextComponentString(out.toString()));
        }
    }
    
    @Override
    public void sendStatusMessage(final String message, final boolean hotBar) {
        this.player.func_146105_b((ITextComponent)new TextComponentString(message), hotBar);
    }
    
    @Override
    public void sendStatusMessage(final IFormattedText message, final boolean hotBar) {
        this.player.func_146105_b((ITextComponent)new TextComponentString(message.getText()), hotBar);
    }
    
    @Override
    public int getHotbarSize() {
        return 9;
    }
    
    @Override
    public IItemStack getHotbarStack(final int i) {
        return (i < 0 || i >= 9) ? null : CraftTweakerMC.getIItemStack(this.player.field_71071_by.func_70301_a(i));
    }
    
    @Override
    public int getInventorySize() {
        return this.player.field_71071_by.func_70302_i_();
    }
    
    @Override
    public IItemStack getInventoryStack(final int i) {
        return CraftTweakerMC.getIItemStack(this.player.field_71071_by.func_70301_a(i));
    }
    
    @Override
    public IItemStack getCurrentItem() {
        return CraftTweakerMC.getIItemStack(this.player.field_71071_by.func_70448_g());
    }
    
    @Override
    public boolean isCreative() {
        return this.player.field_71075_bZ.field_75098_d;
    }
    
    @Override
    public boolean isAdventure() {
        return !this.player.field_71075_bZ.field_75099_e;
    }
    
    @Override
    public void openBrowser(final String url) {
        if (this.player instanceof EntityPlayerMP) {
            CraftTweaker.NETWORK.sendTo((IMessage)new MessageOpenBrowser(url), (EntityPlayerMP)this.player);
        }
    }
    
    @Override
    public void setCooldown(final IItemStack item, final int time) {
        this.player.func_184811_cZ().func_185145_a(CraftTweakerMC.getItemStack(item).func_77973_b(), time);
    }
    
    @Override
    public float getCooldown(final IItemStack item) {
        return this.player.func_184811_cZ().func_185143_a(CraftTweakerMC.getItemStack(item).func_77973_b(), 0.0f);
    }
    
    @Override
    public void copyToClipboard(final String value) {
        if (this.player instanceof EntityPlayerMP) {
            CraftTweaker.NETWORK.sendTo((IMessage)new MessageCopyClipboard(value), (EntityPlayerMP)this.player);
        }
    }
    
    @Override
    public boolean equals(final Object other) {
        return other != null && other.getClass() == this.getClass() && ((MCPlayer)other).player == this.player;
    }
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 23 * hash + ((this.player != null) ? this.player.hashCode() : 0);
        return hash;
    }
    
    @Override
    public void give(final IItemStack stack) {
        final ItemStack itemstack = CraftTweakerMC.getItemStack(stack).func_77946_l();
        ItemHandlerHelper.giveItemToPlayer(this.player, itemstack);
    }
    
    @Override
    public void teleport(final Position3f pos) {
        this.player.func_70107_b((double)pos.getX(), (double)pos.getY(), (double)pos.getZ());
    }
    
    @Override
    public void changeDimension(final int dimensionId) {
        this.player.func_184204_a(dimensionId);
    }
    
    @Override
    public int getScore() {
        return this.player.func_71037_bA();
    }
    
    @Override
    public void addScore(final int amount) {
        this.player.func_85039_t(amount);
    }
    
    @Override
    public void setScore(final int amount) {
        this.player.func_85040_s(amount);
    }
    
    @Override
    public IFoodStats getFoodStats() {
        return new MCFoodStats(this.player.func_71024_bL());
    }
    
    @Override
    public void executeCommand(final String rawCommand) {
        final MinecraftServer server = this.player.func_184102_h();
        if (server != null) {
            server.func_71187_D().func_71556_a((net.minecraft.command.ICommandSender)this.player, rawCommand);
        }
    }
    
    @Override
    public boolean isDamageDisabled() {
        return this.player.field_71075_bZ.field_75102_a;
    }
    
    @Override
    public void setDamageDisabled(final boolean disabled) {
        this.player.field_71075_bZ.field_75102_a = disabled;
    }
    
    @Override
    public boolean canFly() {
        return this.player.field_71075_bZ.field_75101_c;
    }
    
    @Override
    public void setCanFly(final boolean canFly) {
        this.player.field_71075_bZ.field_75101_c = canFly;
    }
    
    @Override
    public boolean canEdit() {
        return this.player.field_71075_bZ.field_75099_e;
    }
    
    @Override
    public void setCanEdit(final boolean canEdit) {
        this.player.field_71075_bZ.field_75099_e = canEdit;
    }
    
    @Override
    public String getUUID() {
        return EntityPlayer.func_146094_a(this.player.func_146103_bH()).toString().toLowerCase();
    }
    
    @Override
    public IEntityItem dropItem(final boolean dropAll) {
        return new MCEntityItem(this.player.func_71040_bB(dropAll));
    }
    
    @Override
    public IEntityItem dropItem(final IItemStack item) {
        return new MCEntityItem(this.player.func_71019_a(CraftTweakerMC.getItemStack(item), false));
    }
}
