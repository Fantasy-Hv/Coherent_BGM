package com.yian.cherentbgm;

import com.mojang.logging.LogUtils;
import net.minecraft.sounds.Music;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.client.event.SelectMusicEvent;
import org.slf4j.Logger;

@EventBusSubscriber
public class EventHandler {
    private static final int ONE_SECOND = 20;// 20 ticks per second
    private static  int minDelay = 1200; // 1min
    private static  int maxDelay = 6000; // 5min
    static Logger LOGGER = LogUtils.getLogger();
    @SubscribeEvent
    public static void handleEvent(SelectMusicEvent event) {
        Music music = event.getMusic();
        if (music == null) return;

        boolean should_replace = music.replaceCurrentMusic()|| event.getPlayingMusic() == null;
        Music new_music = new Music(music.getEvent(), minDelay,maxDelay, should_replace );

        event.setMusic(new_music);
    }
    @SubscribeEvent
    public static void changeInterval(ModConfigEvent.Reloading event) {
        if(event.getConfig().getModId().equals(CoherentBGM.MODID)){
            minDelay = Config.MUSIC_MIN_INTERVAL.get();
            maxDelay = Config.MUSIC_MAX_INTERVAL.get();
            LOGGER.debug("coherentbgm:EventInterceptor: interval :{{}s,{}s} ",minDelay,maxDelay );
        }
    }
}
