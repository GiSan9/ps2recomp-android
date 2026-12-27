cmake_minimum_required(VERSION 3.22.1)
project(ps2recomp_native)

set(CMAKE_CXX_STANDARD 20)
add_compile_options(-O3 -ffast-math -fno-exceptions)

include_directories(${CMAKE_SOURCE_DIR}/../../../../recomp_out)

add_library(ps2recomp SHARED
    main_native.cpp
    gs_vulkan_stub.cpp
)

find_library(log-lib log)
find_library(android-lib android)

target_link_libraries(ps2recomp
    ${log-lib}
    ${android-lib}
)
