const {
  Schema,
  model
} = require("mongoose");

const UserSchema = new Schema({
  name: {
    type: String,
    required: true,
    maxlength: 50
  },
  password:{
    type: Number,
    required: true,
   
  },
  age:{
    type :Number,
    required: true,
    min : 0
  },
  createdAt: {
    type: Date,
    default: Date.now,
  },
});

// const UserModel = model("express_Users", UserSchema)
const UserModel = model("User", UserSchema, "express_Users");


module.exports = UserModel