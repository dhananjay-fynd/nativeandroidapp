cmake_minimum_required(VERSION 3.18.1)

project("react_featureflagsjni")

add_library(react_featureflagsjni SHARED
        react_featureflagsjni_stub.cpp)

target_link_libraries(react_featureflagsjni
        log)
