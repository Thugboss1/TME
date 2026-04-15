// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftbquests.quest.Quest;
import net.minecraft.world.biome.Biome;

public class BiomeTask extends Task
{
    public Biome biome;
    
    public BiomeTask(final Quest quest) {
        super(quest);
        this.biome = null;
    }
    
    @Override
    public TaskType getType() {
        return FTBQuestsTasks.BIOME;
    }
    
    @Override
    public void writeData(final NBTTagCompound nbt) {
        super.writeData(nbt);
        if (this.biome != null) {
            nbt.func_74778_a("biome", this.biome.getRegistryName().toString());
        }
    }
    
    @Override
    public void readData(final NBTTagCompound nbt) {
        super.readData(nbt);
        this.biome = (nbt.func_74764_b("biome") ? ((Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation(nbt.func_74779_i("biome")))) : null);
    }
    
    @Override
    public void writeNetData(final DataOut data) {
        super.writeNetData(data);
        data.writeResourceLocation(this.biome.getRegistryName());
    }
    
    @Override
    public void readNetData(final DataIn data) {
        super.readNetData(data);
        this.biome = (Biome)Biome.field_185377_q.func_82594_a((Object)data.readResourceLocation());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getConfig(final ConfigGroup config) {
        super.getConfig(config);
        config.addString("biome", () -> (this.biome == null) ? "" : this.biome.getRegistryName().toString(), v -> {
            Biome biome;
            if (v.isEmpty()) {
                biome = null;
            }
            else {
                biome = (Biome)Biome.field_185377_q.func_82594_a((Object)new ResourceLocation(v));
            }
            this.biome = biome;
        }, "").setDisplayName((ITextComponent)new TextComponentTranslation("ftbquests.task.ftbquests.biome", new Object[0]));
    }
    
    @Override
    public String getAltTitle() {
        return I18n.func_135052_a("ftbquests.task.ftbquests.biome", new Object[0]) + ": " + TextFormatting.DARK_GREEN + ((this.biome == null) ? "null" : this.biome.getRegistryName());
    }
    
    @Override
    public int autoSubmitOnPlayerTick() {
        return 20;
    }
    
    @Override
    public TaskData createData(final QuestData data) {
        return new Data(this, data);
    }
    
    public static class Data extends BooleanTaskData<BiomeTask>
    {
        private Data(final BiomeTask task, final QuestData data) {
            super(task, data);
        }
        
        @Override
        public boolean canSubmit(final EntityPlayerMP player) {
            return player.field_70170_p.func_180494_b(player.func_180425_c()) == ((BiomeTask)this.task).biome && !player.func_175149_v();
        }
    }
}
