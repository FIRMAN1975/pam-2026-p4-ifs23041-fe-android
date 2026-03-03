package org.delcom.pam_p4_ifs23041.helper

class ConstHelper {
    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),

        Fruits(path = "fruits"),
        FruitsAdd(path = "fruits/add"),

        FruitsDetail(path = "fruits/{fruitId}"),
        FruitsEdit(path = "fruits/{fruitId}/edit"),

    }
}