// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import net.minecraft.entity.Entity;
import dev.latvian.kubejs.player.PlayerJS;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.quest.QuestData;
import dev.latvian.kubejs.documentation.T;
import dev.latvian.kubejs.documentation.Info;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import dev.latvian.kubejs.documentation.P;
import dev.latvian.kubejs.world.WorldJS;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftbquests.quest.QuestObjectType;
import com.feed_the_beast.ftbquests.quest.QuestShape;
import java.util.Map;
import dev.latvian.kubejs.documentation.DisplayName;

@DisplayName("FTB Quests Integration")
public class FTBQuestsKubeJSWrapper
{
    public Map<String, QuestShape> getQuestShapes() {
        return QuestShape.MAP;
    }
    
    public Map<String, QuestObjectType> getQuestObjectTypes() {
        return QuestObjectType.NAME_MAP.map;
    }
    
    public Map<String, ChangeProgress> getChangeProgressTypes() {
        return ChangeProgress.NAME_MAP.map;
    }
    
    @Info("Currently loaded quest file. Can be null")
    public QuestFile getFile(@P("world") final WorldJS world) {
        final QuestFile f = FTBQuests.PROXY.getQuestFile(world.minecraftWorld);
        if (f == null) {
            throw new NullPointerException("Quest file isn't loaded!");
        }
        return f;
    }
    
    @Nullable
    @Info("Quest data from team UID")
    public QuestData getData(@P("world") final WorldJS world, @P("team") @T(short.class) final Number team) {
        return this.getFile(world).getData(team.shortValue());
    }
    
    @Nullable
    @Info("Quest data from team ID")
    public QuestData getData(@P("world") final WorldJS world, @P("team") final String team) {
        return this.getFile(world).getData(team);
    }
    
    @Nullable
    @Info("Quest data from player")
    public QuestData getData(@P("player") final PlayerJS player) {
        return this.getFile(player.getWorld()).getData((Entity)player.minecraftPlayer);
    }
    
    @Nullable
    @Info("Quest object from object UID")
    public QuestObjectBase getObject(@P("world") final WorldJS world, @P("id") final Object id) {
        final QuestFile file = this.getFile(world);
        return file.getBase(file.getID(id));
    }
}
