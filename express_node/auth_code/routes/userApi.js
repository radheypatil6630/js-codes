const express = require("express");
const router = express.Router();

const UserModel = require('./../model')
const { model } = require("mongoose");


router.get("/users", async (req, res) => {
    try {
        const users = await UserModel.find()

        res.send(users)
    } catch (error) {
        res.status(500).json({
            success: false,
            message: error.message
        })
    }
})

router.post("/users/sign_up", async (req, res) => {
    try {
        const { name, password, age } = req.body;
        const newUser = new UserModel({
            name,
            password,
            age
        });

        await newUser.save();

          res.json({
      success: true,
      message: "User created successfully",
      data: newUser,
    });

    } catch (error) {
        res.status(500).json({
            success: false,
            message: error.message
        })
    }
})

module.exports = router