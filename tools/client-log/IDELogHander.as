package com.tencent.morefun.framework.log.handler
{
    import com.netease.protobuf.Message;
    import com.tencent.morefun.framework.log.interfaces.ILogHandler;
    import flash.external.ExternalInterface;

    // Local development replacement; compiled into a COPY of naruto.core.swf.
    public class IDELogHander implements ILogHandler
    {
        public function IDELogHander() { super(); }
        private function emit(line:String):void
        {
            try {
                if (ExternalInterface.available) {
                    ExternalInterface.call("narutoClientLog", line);
                }
            } catch (error:Error) {
                // Diagnostics must never break the game's logging/response loop.
            }
        }
        public function flush(values:Array):void { emit(values.join("\t")); }
        public function flush2Channel(channel:int, values:Array):void {
            emit("channel=" + channel + "\t" + values.join("\t"));
        }
        public function flushMessage(message:Message):void { emit(String(message)); }
        public function clearChannel(channel:int):void {}
        public function autoSetNull():void {}
    }
}
