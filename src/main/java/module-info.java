module SimpleQL {
    requires java.sql;
    requires org.slf4j;
    exports dev.ehilynxin.simple_ql;
    exports dev.ehilynxin.simple_ql.exception;
    exports dev.ehilynxin.simple_ql.annotation;
    exports dev.ehilynxin.simple_ql.data;
    exports dev.ehilynxin.simple_ql.implementor;
    exports dev.ehilynxin.simple_ql.query;
    exports dev.ehilynxin.simple_ql.thread;
}